package defpackage;
public final class gzd implements m1e {
    public final short a;

    public gzd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return m1e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof m1e) {
                m1e m1eVar = (m1e) obj;
                if (this.a == m1eVar.zza() && g1e.a.equals(m1eVar.zzb())) {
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
        return (this.a ^ 14552422) + (g1e.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + g1e.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final g1e zzb() {
        return g1e.a;
    }
}
