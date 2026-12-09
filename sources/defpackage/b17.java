package defpackage;
public final class b17 {
    public final Object a;
    public final byte b;

    public b17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof b27) {
            this.b = (byte) 2;
        } else {
            mc8.i();
            throw null;
        }
    }
}
