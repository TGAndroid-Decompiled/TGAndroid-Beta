package defpackage;
public final class hrf {
    public static final hrf c;
    public static final hrf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (prf.d) {
            d = null;
            c = null;
            return;
        }
        d = new hrf(false, null);
        c = new hrf(true, null);
    }

    public hrf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
