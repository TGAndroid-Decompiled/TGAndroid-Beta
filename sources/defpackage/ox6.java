package defpackage;
public final class ox6 {
    public final Object a;
    public final byte b;

    public ox6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof oy6) {
            this.b = (byte) 2;
        } else {
            vd8.d();
            throw null;
        }
    }
}
