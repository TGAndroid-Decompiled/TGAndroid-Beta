package defpackage;
public final class ty implements y49 {
    public final byte a;

    public ty(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return y49.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof y49) {
                y49 y49Var = (y49) obj;
                if (this.a == y49Var.tag() && x49.a.equals(y49Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (x49.a.hashCode() ^ 2041407134);
    }

    @Override
    public final x49 intEncoding() {
        return x49.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + x49.a + ')';
    }
}
