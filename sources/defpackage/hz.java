package defpackage;
public final class hz implements w69 {
    public final byte a;

    public hz(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return w69.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w69) {
                w69 w69Var = (w69) obj;
                if (this.a == w69Var.tag() && v69.a.equals(w69Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (v69.a.hashCode() ^ 2041407134);
    }

    @Override
    public final v69 intEncoding() {
        return v69.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + v69.a + ')';
    }
}
