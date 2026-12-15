package defpackage;
public final class qyd {
    public static final qyd c;
    public static final qyd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (izd.f) {
            d = null;
            c = null;
            return;
        }
        d = new qyd(false, null);
        c = new qyd(true, null);
    }

    public qyd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
