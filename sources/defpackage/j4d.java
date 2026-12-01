package defpackage;
public class j4d extends Exception {
    public final int a;

    public j4d(int i, String str) {
        super(str);
        this.a = i;
    }

    public j4d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
