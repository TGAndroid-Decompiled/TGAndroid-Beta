package defpackage;
public final class fxd {
    public static final fxd c;
    public static final fxd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (xxd.f) {
            d = null;
            c = null;
            return;
        }
        d = new fxd(false, null);
        c = new fxd(true, null);
    }

    public fxd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
