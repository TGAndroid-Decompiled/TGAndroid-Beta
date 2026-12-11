package defpackage;
public class q7d extends Exception {
    public final int a;

    public q7d(int i, String str) {
        super(str);
        this.a = i;
    }

    public q7d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
