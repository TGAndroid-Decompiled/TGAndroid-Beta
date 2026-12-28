package defpackage;
public final class ndi {
    public static final ndi c;
    public static final ndi d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (vdi.d) {
            d = null;
            c = null;
            return;
        }
        d = new ndi(false, null);
        c = new ndi(true, null);
    }

    public ndi(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
