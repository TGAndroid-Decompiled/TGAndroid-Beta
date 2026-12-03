package defpackage;
public final class rud {
    public static final rud c;
    public static final rud d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (jvd.f) {
            d = null;
            c = null;
            return;
        }
        d = new rud(false, null);
        c = new rud(true, null);
    }

    public rud(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
