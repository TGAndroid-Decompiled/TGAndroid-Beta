package defpackage;
public final class umf {
    public static final umf c;
    public static final umf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (cnf.d) {
            d = null;
            c = null;
            return;
        }
        d = new umf(false, null);
        c = new umf(true, null);
    }

    public umf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
