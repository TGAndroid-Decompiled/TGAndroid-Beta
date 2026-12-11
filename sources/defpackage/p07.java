package defpackage;
public final class p07 {
    public final Object a;
    public final byte b;

    public p07(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof p17) {
            this.b = (byte) 2;
        } else {
            dc8.i();
            throw null;
        }
    }
}
