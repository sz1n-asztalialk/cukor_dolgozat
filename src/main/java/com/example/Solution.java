/*
* File: Solution.java
* Author: Dóra Boglárka
* Copyright: 2026, Dóra Boglárka
* Group: Szoft-I-N
* Date: 2026-03-16
* Github: https://github.com/kalae1337/
* Licenc: MIT
*/

package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Solution {

    public void task01() {

        Scanner scan = new Scanner(System.in);

        List<Double> targetList = new ArrayList<>();

        for(int i = 0; i<5; i++){
            System.out.print("Mázsa: ");
            String target = scan.nextLine();
            if (target.isEmpty()){
                System.out.println("Kérlek számot adj meg!");
                break;
            }
            double doubleTarget = Double.parseDouble(target);
            if (doubleTarget > 0){
            
                targetList.add(doubleTarget);
            }else {
                System.out.println("Vége");
                break;
            }
        }

        printTargets(targetList);

        scan.close();

    }

    public void printTargets( List<Double> targetList) {
        for (int i = 0; i < targetList.size(); i++) {
            System.out.println(targetList.get(i));
        }
    }
}
