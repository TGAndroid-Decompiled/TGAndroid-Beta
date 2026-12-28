package defpackage;
public final class o8g implements p9g {
    public final byte a;

    public o8g(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return p9g.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p9g) {
                p9g p9gVar = (p9g) obj;
                if (this.a == p9gVar.zza() && h9g.a.equals(p9gVar.zzb())) {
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
        return (this.a ^ 14552422) + (h9g.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + h9g.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final h9g zzb() {
        return h9g.a;
    }
}
