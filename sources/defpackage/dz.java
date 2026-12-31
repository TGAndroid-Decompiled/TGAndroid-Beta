package defpackage;
public final class dz implements p19 {
    public final byte a;

    public dz(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return p19.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p19) {
                p19 p19Var = (p19) obj;
                if (this.a == p19Var.tag() && o19.a.equals(p19Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (o19.a.hashCode() ^ 2041407134);
    }

    @Override
    public final o19 intEncoding() {
        return o19.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + o19.a + ')';
    }
}
