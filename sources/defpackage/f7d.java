package defpackage;
public class f7d extends Exception {
    public final int a;

    public f7d(int i, String str) {
        super(str);
        this.a = i;
    }

    public f7d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
