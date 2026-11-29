package defpackage;
public final class crd implements ksd {
    public final byte a;

    public crd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ksd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ksd) {
                ksd ksdVar = (ksd) obj;
                if (this.a == ksdVar.zza() && esd.a.equals(ksdVar.zzb())) {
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
        return (this.a ^ 14552422) + (esd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + esd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final esd zzb() {
        return esd.a;
    }
}
