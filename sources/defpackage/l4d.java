package defpackage;
public class l4d extends Exception {
    public final int a;

    public l4d(int i, String str) {
        super(str);
        this.a = i;
    }

    public l4d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
