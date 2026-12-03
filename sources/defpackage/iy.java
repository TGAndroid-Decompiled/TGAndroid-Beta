package defpackage;
public final class iy implements w19 {
    public final byte a;

    public iy(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return w19.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w19) {
                w19 w19Var = (w19) obj;
                if (this.a == w19Var.tag() && v19.a.equals(w19Var.intEncoding())) {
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
        return (this.a ^ 14552422) + (v19.a.hashCode() ^ 2041407134);
    }

    @Override
    public final v19 intEncoding() {
        return v19.a;
    }

    @Override
    public final int tag() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + v19.a + ')';
    }
}
