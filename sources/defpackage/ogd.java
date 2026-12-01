package defpackage;
public final class ogd implements rhd {
    public final byte a;

    public ogd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return rhd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rhd) {
                rhd rhdVar = (rhd) obj;
                if (this.a == rhdVar.zza() && jhd.a.equals(rhdVar.zzb())) {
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
        return (this.a ^ 14552422) + (jhd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + jhd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final jhd zzb() {
        return jhd.a;
    }
}
