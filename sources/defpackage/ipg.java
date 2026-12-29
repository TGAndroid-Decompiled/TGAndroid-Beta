package defpackage;
public final class ipg {
    public static final ipg c;
    public static final ipg d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (aqg.f) {
            d = null;
            c = null;
            return;
        }
        d = new ipg(false, null);
        c = new ipg(true, null);
    }

    public ipg(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
