package defpackage;
public final class rae {
    public static final rae c;
    public static final rae d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (jbe.f) {
            d = null;
            c = null;
            return;
        }
        d = new rae(false, null);
        c = new rae(true, null);
    }

    public rae(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
