package defpackage;
public final class m17 {
    public final Object a;
    public final byte b;

    public m17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof m27) {
            this.b = (byte) 2;
        } else {
            id8.h();
            throw null;
        }
    }
}
