package defpackage;
public final class ux implements g19 {
    public final byte a;

    public ux(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return g19.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g19) {
                g19 g19Var = (g19) obj;
                if (this.a == g19Var.tag() && f19.a.equals(g19Var.intEncoding())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int hashCode() {
        return (this.a ^ 14552422) + (f19.a.hashCode() ^ 2041407134);
    }

    @Override
    public final f19 intEncoding() {
        return f19.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + f19.a + ')';
    }
}
