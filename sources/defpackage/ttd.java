package defpackage;
public final class ttd {
    public static final ttd c;
    public static final ttd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (lud.f) {
            d = null;
            c = null;
            return;
        }
        d = new ttd(false, null);
        c = new ttd(true, null);
    }

    public ttd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
