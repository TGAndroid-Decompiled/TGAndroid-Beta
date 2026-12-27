package defpackage;
public final class hvf {
    public static final hvf c;
    public static final hvf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (zvf.f) {
            d = null;
            c = null;
            return;
        }
        d = new hvf(false, null);
        c = new hvf(true, null);
    }

    public hvf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
