package defpackage;
public final class ux implements f19 {
    public final byte a;

    public ux(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return f19.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f19) {
                f19 f19Var = (f19) obj;
                if (this.a == f19Var.tag() && e19.a.equals(f19Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (e19.a.hashCode() ^ 2041407134);
    }

    @Override
    public final e19 intEncoding() {
        return e19.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + e19.a + ')';
    }
}
