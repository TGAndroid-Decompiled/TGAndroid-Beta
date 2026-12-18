package defpackage;
public final class n1g {
    public static final n1g c;
    public static final n1g d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (v1g.d) {
            d = null;
            c = null;
            return;
        }
        d = new n1g(false, null);
        c = new n1g(true, null);
    }

    public n1g(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
