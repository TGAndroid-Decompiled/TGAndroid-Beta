package defpackage;
public final class fz6 {
    public final Object a;
    public final byte b;

    public fz6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof g07) {
            this.b = (byte) 2;
        } else {
            zf8.d();
            throw null;
        }
    }
}
