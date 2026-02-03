import java.util.Scanner;
 class Armstrong {



    public static void main(String[] args) {
        int sum=0;
       
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int temp=n;
        int digits=String.valueOf(n).length();
        while(temp>0){
            int d=temp%10;
            sum=sum+(int)Math.pow(d,digits);
            temp=temp/10;
        }
        if(sum==n){
            System.out.println("armstrong");
          }else{
            System.out.println("not a armstrong");
        }
        }
            
        }
    
