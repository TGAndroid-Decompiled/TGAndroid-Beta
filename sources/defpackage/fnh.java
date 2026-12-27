package defpackage;
public final class fnh {
    public static final fnh c;
    public static final fnh d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (nnh.d) {
            d = null;
            c = null;
            return;
        }
        d = new fnh(false, null);
        c = new fnh(true, null);
    }

    public fnh(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
