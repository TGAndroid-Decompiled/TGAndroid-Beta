package defpackage;
public final class vmf {
    public static final vmf c;
    public static final vmf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (dnf.d) {
            d = null;
            c = null;
            return;
        }
        d = new vmf(false, null);
        c = new vmf(true, null);
    }

    public vmf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
