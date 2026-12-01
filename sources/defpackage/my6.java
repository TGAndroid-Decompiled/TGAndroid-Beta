package defpackage;
public final class my6 {
    public final Object a;
    public final byte b;

    public my6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof nz6) {
            this.b = (byte) 2;
        } else {
            ze8.d();
            throw null;
        }
    }
}
