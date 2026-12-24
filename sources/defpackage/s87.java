package defpackage;
public final class s87 {
    public final Object a;
    public final byte b;

    public s87(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof t97) {
            this.b = (byte) 2;
        } else {
            qf8.d();
            throw null;
        }
    }
}
