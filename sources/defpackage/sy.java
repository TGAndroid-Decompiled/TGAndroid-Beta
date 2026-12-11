package defpackage;
public final class sy implements n49 {
    public final byte a;

    public sy(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return n49.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n49) {
                n49 n49Var = (n49) obj;
                if (this.a == n49Var.tag() && m49.a.equals(n49Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (m49.a.hashCode() ^ 2041407134);
    }

    @Override
    public final m49 intEncoding() {
        return m49.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + m49.a + ')';
    }
}
