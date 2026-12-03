package defpackage;
public final class jy implements x19 {
    public final byte a;

    public jy(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return x19.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof x19) {
                x19 x19Var = (x19) obj;
                if (this.a == x19Var.tag() && w19.a.equals(x19Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (w19.a.hashCode() ^ 2041407134);
    }

    @Override
    public final w19 intEncoding() {
        return w19.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + w19.a + ')';
    }
}
