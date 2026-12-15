package defpackage;
public final class j17 {
    public final Object a;
    public final byte b;

    public j17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof j27) {
            this.b = (byte) 2;
        } else {
            fd8.h();
            throw null;
        }
    }
}
