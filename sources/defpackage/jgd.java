package defpackage;
public final class jgd implements qhd {
    public final byte a;

    public jgd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return qhd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qhd) {
                qhd qhdVar = (qhd) obj;
                if (this.a == qhdVar.zza() && khd.a.equals(qhdVar.zzb())) {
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
        return (this.a ^ 14552422) + (khd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + khd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final khd zzb() {
        return khd.a;
    }
}
