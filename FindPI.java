package loop4;

public class FindPI {
	public static void main(String[]args) {
		double pi =0.0;
		for(int i=1;i<=100;i++)
			pi+=Math.pow(-1, i+1)/(2*i-1);
		pi*=4;
		 System.out.println("PI for i = 100 is: " + pi);
		 pi =0.0;
		for(int i=1;i<=1000;i++)
			pi+=Math.pow(-1, i+1)/(2*i-1);
		pi*=4;
		System.out.println("PI for i = 1000 is: " + pi);
		 pi =0.0;
		for(int i=1;i<=10000;i++)
			pi+=Math.pow(-1, i+1)/(2*i-1);
		pi*=4;
		 System.out.println("PI for i = 10000 is: " + pi);
	}
	

}
