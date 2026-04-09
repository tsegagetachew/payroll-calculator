package com.pluralsight;

import java.util.Scanner;

public class payroll_calculator {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scan.nextLine();

        System.out.print(" Enter hours worked: ");
        float hoursWorked = scan.nextFloat();

        System.out.print("Enter your pay rate:($/hr: ");
        float payRate = scan.nextFloat();

        float grossPay = hoursWorked * payRate;

        System.out.println("\n -- Payroll Summary ---");
        System.out.println("Employee Name: " + name);
        System.out.printf("Gross Pay:   $%.2f%n" , grossPay);



        }
    }


