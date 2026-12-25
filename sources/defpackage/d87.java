package defpackage;
public final class d87 {
    public final Object a;
    public final byte b;

    public d87(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof e97) {
            this.b = (byte) 2;
        } else {
            qe8.d();
            throw null;
        }
    }
}
