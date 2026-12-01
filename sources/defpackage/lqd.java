package defpackage;
public final class lqd implements rsd {
    public final short a;

    public lqd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return rsd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rsd) {
                rsd rsdVar = (rsd) obj;
                if (this.a == rsdVar.zza() && ksd.a.equals(rsdVar.zzb())) {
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
        return (this.a ^ 14552422) + (ksd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ksd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ksd zzb() {
        return ksd.a;
    }
}
