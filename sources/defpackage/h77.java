package defpackage;
public final class h77 {
    public final Object a;
    public final byte b;

    public h77(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof h87) {
            this.b = (byte) 2;
        } else {
            ce8.d();
            throw null;
        }
    }
}
