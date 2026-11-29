package defpackage;
public final class gx6 {
    public final Object a;
    public final byte b;

    public gx6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof gy6) {
            this.b = (byte) 2;
        } else {
            vr8.c();
            throw null;
        }
    }
}
