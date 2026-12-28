package defpackage;
public final class olg {
    public static final olg c;
    public static final olg d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (gmg.f) {
            d = null;
            c = null;
            return;
        }
        d = new olg(false, null);
        c = new olg(true, null);
    }

    public olg(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
