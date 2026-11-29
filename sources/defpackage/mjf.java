package defpackage;
public final class mjf {
    public static final mjf c;
    public static final mjf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (ujf.d) {
            d = null;
            c = null;
            return;
        }
        d = new mjf(false, null);
        c = new mjf(true, null);
    }

    public mjf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
