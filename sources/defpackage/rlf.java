package defpackage;
public final class rlf {
    public static final rlf c;
    public static final rlf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (zlf.d) {
            d = null;
            c = null;
            return;
        }
        d = new rlf(false, null);
        c = new rlf(true, null);
    }

    public rlf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
