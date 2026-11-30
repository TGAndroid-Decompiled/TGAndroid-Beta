package defpackage;
public final class osd {
    public static final osd c;
    public static final osd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (gtd.f) {
            d = null;
            c = null;
            return;
        }
        d = new osd(false, null);
        c = new osd(true, null);
    }

    public osd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
