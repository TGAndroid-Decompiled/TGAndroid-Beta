package defpackage;
public final class mw6 {
    public final Object a;
    public final byte b;

    public mw6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof nx6) {
            this.b = (byte) 2;
        } else {
            q09.c();
            throw null;
        }
    }
}
