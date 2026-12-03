package defpackage;
public class i5d extends Exception {
    public final int a;

    public i5d(int i, String str) {
        super(str);
        this.a = i;
    }

    public i5d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
