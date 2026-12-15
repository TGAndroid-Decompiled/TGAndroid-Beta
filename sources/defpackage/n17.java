package defpackage;
public final class n17 {
    public final Object a;
    public final byte b;

    public n17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof n27) {
            this.b = (byte) 2;
        } else {
            jd8.h();
            throw null;
        }
    }
}
