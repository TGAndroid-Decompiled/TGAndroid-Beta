package defpackage;
public final class ez6 {
    public final Object a;
    public final byte b;

    public ez6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof f07) {
            this.b = (byte) 2;
        } else {
            yf8.d();
            throw null;
        }
    }
}
