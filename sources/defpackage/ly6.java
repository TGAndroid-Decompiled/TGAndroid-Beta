package defpackage;
public final class ly6 {
    public final Object a;
    public final byte b;

    public ly6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof mz6) {
            this.b = (byte) 2;
        } else {
            we8.d();
            throw null;
        }
    }
}
