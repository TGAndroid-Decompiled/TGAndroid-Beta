package defpackage;
public final class mwd {
    public static final mwd c;
    public static final mwd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (exd.f) {
            d = null;
            c = null;
            return;
        }
        d = new mwd(false, null);
        c = new mwd(true, null);
    }

    public mwd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
