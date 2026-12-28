package defpackage;
public final class hz implements e59 {
    public final byte a;

    public hz(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return e59.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e59) {
                e59 e59Var = (e59) obj;
                if (this.a == e59Var.tag() && d59.a.equals(e59Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (d59.a.hashCode() ^ 2041407134);
    }

    @Override
    public final d59 intEncoding() {
        return d59.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + d59.a + ')';
    }
}
