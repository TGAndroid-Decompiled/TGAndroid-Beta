package defpackage;
public final class ty implements p79 {
    public final byte a;

    public ty(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return p79.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p79) {
                p79 p79Var = (p79) obj;
                if (this.a == p79Var.tag() && o79.a.equals(p79Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (o79.a.hashCode() ^ 2041407134);
    }

    @Override
    public final o79 intEncoding() {
        return o79.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + o79.a + ')';
    }
}
