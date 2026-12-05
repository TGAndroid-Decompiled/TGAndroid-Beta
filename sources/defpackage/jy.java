package defpackage;
public final class jy implements e39 {
    public final byte a;

    public jy(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return e39.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e39) {
                e39 e39Var = (e39) obj;
                if (this.a == e39Var.tag() && d39.a.equals(e39Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (d39.a.hashCode() ^ 2041407134);
    }

    @Override
    public final d39 intEncoding() {
        return d39.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + d39.a + ')';
    }
}
