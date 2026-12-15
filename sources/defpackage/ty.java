package defpackage;
public final class ty implements p59 {
    public final byte a;

    public ty(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return p59.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p59) {
                p59 p59Var = (p59) obj;
                if (this.a == p59Var.tag() && o59.a.equals(p59Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (o59.a.hashCode() ^ 2041407134);
    }

    @Override
    public final o59 intEncoding() {
        return o59.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + o59.a + ')';
    }
}
