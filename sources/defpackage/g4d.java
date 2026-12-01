package defpackage;
public class g4d extends Exception {
    public final int a;

    public g4d(int i, String str) {
        super(str);
        this.a = i;
    }

    public g4d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
