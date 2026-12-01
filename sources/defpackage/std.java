package defpackage;
public final class std {
    public static final std c;
    public static final std d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (kud.f) {
            d = null;
            c = null;
            return;
        }
        d = new std(false, null);
        c = new std(true, null);
    }

    public std(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
