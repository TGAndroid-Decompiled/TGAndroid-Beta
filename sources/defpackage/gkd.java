package defpackage;
public final class gkd implements nld {
    public final byte a;

    public gkd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return nld.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nld) {
                nld nldVar = (nld) obj;
                if (this.a == nldVar.zza() && hld.a.equals(nldVar.zzb())) {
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
        return (this.a ^ 14552422) + (hld.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + hld.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final hld zzb() {
        return hld.a;
    }
}
