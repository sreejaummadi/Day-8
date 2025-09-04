package com.codegnan.ControlStatements;

import java.util.Scanner;

public class CanteenSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        // Prices of items
        int teaPrice = 10;
        int coffeePrice = 15;
        int samosaPrice = 20;
        int teaQty = 0, coffeeQty = 0, samosaQty = 0;

        double taxRate = 0.05;

        do {
            System.out.println("\n=================== Canteen Menu ==================");
            System.out.println("1. View Menu");
            System.out.println("2. Order Items");
            System.out.println("3. View Bill");
            System.out.println("4. Checkout and Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Menu ---");
                    System.out.println("1. Tea     - ₹" + teaPrice);
                    System.out.println("2. Coffee  - ₹" + coffeePrice);
                    System.out.println("3. Samosa  - ₹" + samosaPrice);
                    break;

                case 2:
                    System.out.print("Enter item number to order (1-3): ");
                    int item = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    if (qty <= 0) {
                        System.out.println("Quantity must be greater than 0.");
                        break;
                    }

                    switch (item) {
                        case 1:
                            teaQty += qty;
                            System.out.println(qty + " Tea(s) added.");
                            break;
                        case 2:
                            coffeeQty += qty;
                            System.out.println(qty + " Coffee(s) added.");
                            break;
                        case 3:
                            samosaQty += qty;
                            System.out.println(qty + " Samosa(s) added.");
                            break;
                        default:
                            System.out.println("Invalid item number. Please choose between 1-3.");
                    }
                    break;

                case 3:
                    int teaTotal = teaQty * teaPrice;
                    int coffeeTotal = coffeeQty * coffeePrice;
                    int samosaTotal = samosaQty * samosaPrice;
                    int subTotal = teaTotal + coffeeTotal + samosaTotal;
                    double tax = taxRate * subTotal;
                    double grandTotal = subTotal + tax;

                    System.out.println("\n====== Bill ======");
                    if (teaQty > 0) {
                        System.out.println("Tea x " + teaQty + " = ₹" + teaTotal);
                    }
                    if (coffeeQty > 0) {
                        System.out.println("Coffee x " + coffeeQty + " = ₹" + coffeeTotal);
                    }
                    if (samosaQty > 0) {
                        System.out.println("Samosa x " + samosaQty + " = ₹" + samosaTotal);
                    }

                    if (subTotal == 0) {
                        System.out.println("No items ordered yet.");
                    } else {
                        System.out.println("Subtotal: ₹" + subTotal);
                        System.out.println("Tax (5%): ₹" + tax);
                        System.out.println("Total: ₹" + grandTotal);
                    }
                    break;

                case 4:
                    System.out.println("Thank you! Exiting system.");
                    break;

                default:
                    System.out.println("Please enter a choice from 1-4.");
            }

        } while (choice != 4);

        sc.close();
    }
}