package defpackage;
public final class gqd implements nrd {
    public final byte a;

    public gqd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return nrd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nrd) {
                nrd nrdVar = (nrd) obj;
                if (this.a == nrdVar.zza() && hrd.a.equals(nrdVar.zzb())) {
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
        return (this.a ^ 14552422) + (hrd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + hrd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final hrd zzb() {
        return hrd.a;
    }
}
