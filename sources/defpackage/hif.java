package defpackage;
public final class hif implements ijf {
    public final byte a;

    public hif(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ijf.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ijf) {
                ijf ijfVar = (ijf) obj;
                if (this.a == ijfVar.zza() && ajf.a.equals(ijfVar.zzb())) {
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
        return (this.a ^ 14552422) + (ajf.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ajf.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ajf zzb() {
        return ajf.a;
    }
}
