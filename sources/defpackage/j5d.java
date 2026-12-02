package defpackage;
public class j5d extends Exception {
    public final int a;

    public j5d(int i, String str) {
        super(str);
        this.a = i;
    }

    public j5d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
