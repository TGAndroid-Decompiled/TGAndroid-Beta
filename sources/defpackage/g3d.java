package defpackage;
public class g3d extends Exception {
    public final int a;

    public g3d(int i, String str) {
        super(str);
        this.a = i;
    }

    public g3d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
