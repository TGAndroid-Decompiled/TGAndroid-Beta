package defpackage;
public final class l87 {
    public final Object a;
    public final byte b;

    public l87(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof l97) {
            this.b = (byte) 2;
        } else {
            lf8.d();
            throw null;
        }
    }
}
