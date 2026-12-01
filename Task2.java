import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Введите X: ");
        double x=sc.nextDouble();
        System.out.print("Введите N: ");
        int n=sc.nextInt();

        double sum=1;
        int sign=-1;
        
        double power=x*x; 
        double fact=2;

        for (int i=1; i<=n; i++) {
            sum=sum+sign*power/fact;
            sign=-sign;
            power=power*x*x;
            fact=fact*(2*i+1)*(2*i+2);
        }
        System.out.println("cos("+x+") = "+sum);
    }
}
