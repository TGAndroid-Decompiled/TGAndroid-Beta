package defpackage;
public class p1d extends Exception {
    public final int a;

    public p1d(int i, String str) {
        super(str);
        this.a = i;
    }

    public p1d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
