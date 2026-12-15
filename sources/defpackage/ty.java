package defpackage;
public final class ty implements t59 {
    public final byte a;

    public ty(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return t59.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof t59) {
                t59 t59Var = (t59) obj;
                if (this.a == t59Var.tag() && s59.a.equals(t59Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (s59.a.hashCode() ^ 2041407134);
    }

    @Override
    public final s59 intEncoding() {
        return s59.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + s59.a + ')';
    }
}
