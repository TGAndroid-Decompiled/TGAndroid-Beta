package defpackage;
public final class pof {
    public static final pof c;
    public static final pof d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (xof.d) {
            d = null;
            c = null;
            return;
        }
        d = new pof(false, null);
        c = new pof(true, null);
    }

    public pof(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
