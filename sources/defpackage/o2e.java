package defpackage;
public final class o2e {
    public static final o2e c;
    public static final o2e d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (g3e.f) {
            d = null;
            c = null;
            return;
        }
        d = new o2e(false, null);
        c = new o2e(true, null);
    }

    public o2e(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
