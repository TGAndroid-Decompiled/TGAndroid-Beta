package defpackage;
public final class hwd {
    public static final hwd c;
    public static final hwd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (zwd.f) {
            d = null;
            c = null;
            return;
        }
        d = new hwd(false, null);
        c = new hwd(true, null);
    }

    public hwd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
