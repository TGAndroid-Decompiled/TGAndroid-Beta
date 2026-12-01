package defpackage;
public final class hqd implements nsd {
    public final short a;

    public hqd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return nsd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nsd) {
                nsd nsdVar = (nsd) obj;
                if (this.a == nsdVar.zza() && gsd.a.equals(nsdVar.zzb())) {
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
        return (this.a ^ 14552422) + (gsd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + gsd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final gsd zzb() {
        return gsd.a;
    }
}
