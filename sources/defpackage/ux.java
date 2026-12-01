package defpackage;
public final class ux implements c19 {
    public final byte a;

    public ux(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return c19.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c19) {
                c19 c19Var = (c19) obj;
                if (this.a == c19Var.tag() && b19.a.equals(c19Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (b19.a.hashCode() ^ 2041407134);
    }

    @Override
    public final b19 intEncoding() {
        return b19.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + b19.a + ')';
    }
}
