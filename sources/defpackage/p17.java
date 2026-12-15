package defpackage;
public final class p17 {
    public final Object a;
    public final byte b;

    public p17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof p27) {
            this.b = (byte) 2;
        } else {
            ld8.h();
            throw null;
        }
    }
}
