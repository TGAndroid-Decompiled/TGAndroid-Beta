package defpackage;
public final class ty implements v59 {
    public final byte a;

    public ty(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return v59.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof v59) {
                v59 v59Var = (v59) obj;
                if (this.a == v59Var.tag() && u59.a.equals(v59Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (u59.a.hashCode() ^ 2041407134);
    }

    @Override
    public final u59 intEncoding() {
        return u59.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + u59.a + ')';
    }
}
