package defpackage;
public final class soi {
    public static final soi c;
    public static final soi d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (api.d) {
            d = null;
            c = null;
            return;
        }
        d = new soi(false, null);
        c = new soi(true, null);
    }

    public soi(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
