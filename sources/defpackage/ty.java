package defpackage;
public final class ty implements s59 {
    public final byte a;

    public ty(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return s59.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof s59) {
                s59 s59Var = (s59) obj;
                if (this.a == s59Var.tag() && r59.a.equals(s59Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (r59.a.hashCode() ^ 2041407134);
    }

    @Override
    public final r59 intEncoding() {
        return r59.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + r59.a + ')';
    }
}
