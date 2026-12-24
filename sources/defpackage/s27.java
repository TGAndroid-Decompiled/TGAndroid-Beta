package defpackage;
public final class s27 {
    public final Object a;
    public final byte b;

    public s27(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof s37) {
            this.b = (byte) 2;
        } else {
            ze8.h();
            throw null;
        }
    }
}
