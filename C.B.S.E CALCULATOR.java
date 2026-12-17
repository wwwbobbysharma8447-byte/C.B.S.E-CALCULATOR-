package google.com;
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
// Introduce phase of our cbse calculator
       System.out.println("=== WELCOME TO THE CBSE CALCULATOR ===");            
// Taking user input by uaing Scanner class.
         Scanner sc = new Scanner(System.in);
    
// Asking from user about his first subject number .
         System . out . print("Enter your first subject number : ");
        float one = sc.nextInt();
//Asking from user about his Second subject number .
        System.out.print("Enter your second subject number : ");
        float two = sc.nextInt();
// Asking from user about his Third subject number .
             System.out.print("Enter your Third  subject number : ");
             float three = sc.nextInt();
//Asking from user about his Forth subject number .
                   System.out.print("Enter your forth subject number :  ");
                   float four = sc.nextInt();
//Asking from user about his Fifth subject number .
                   System.out.print("Enter your fifth subject number : ");
                   float five = sc.nextInt();
// Calculate aur these numbers carefully and present a satify result . 
                    float sum = ( one + two + three + four + five )*100/500;
// After calculate all these numbers here is your percentage .
                    System.out.println(sum);
 // Say thanks for using Cbse percentage calclator                   
                   
                             
                
             
    }
}