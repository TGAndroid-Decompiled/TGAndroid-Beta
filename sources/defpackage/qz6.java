package defpackage;
public final class qz6 {
    public final Object a;
    public final byte b;

    public qz6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof r07) {
            this.b = (byte) 2;
        } else {
            ab8.i();
            throw null;
        }
    }
}
