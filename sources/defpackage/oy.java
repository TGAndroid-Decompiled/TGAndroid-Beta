package defpackage;
public final class oy implements n39 {
    public final byte a;

    public oy(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return n39.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n39) {
                n39 n39Var = (n39) obj;
                if (this.a == n39Var.tag() && m39.a.equals(n39Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (m39.a.hashCode() ^ 2041407134);
    }

    @Override
    public final m39 intEncoding() {
        return m39.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + m39.a + ')';
    }
}
