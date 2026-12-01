package defpackage;
public final class ptd {
    public static final ptd c;
    public static final ptd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (hud.f) {
            d = null;
            c = null;
            return;
        }
        d = new ptd(false, null);
        c = new ptd(true, null);
    }

    public ptd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
