package defpackage;
public final class jof {
    public static final jof c;
    public static final jof d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (rof.d) {
            d = null;
            c = null;
            return;
        }
        d = new jof(false, null);
        c = new jof(true, null);
    }

    public jof(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
