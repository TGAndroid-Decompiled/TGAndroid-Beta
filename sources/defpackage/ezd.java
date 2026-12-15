package defpackage;
public final class ezd {
    public static final ezd c;
    public static final ezd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (wzd.f) {
            d = null;
            c = null;
            return;
        }
        d = new ezd(false, null);
        c = new ezd(true, null);
    }

    public ezd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
