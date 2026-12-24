package defpackage;
public final class puf {
    public static final puf c;
    public static final puf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (xuf.d) {
            d = null;
            c = null;
            return;
        }
        d = new puf(false, null);
        c = new puf(true, null);
    }

    public puf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
