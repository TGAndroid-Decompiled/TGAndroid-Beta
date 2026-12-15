package defpackage;
public final class ivd implements nxd {
    public final short a;

    public ivd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return nxd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nxd) {
                nxd nxdVar = (nxd) obj;
                if (this.a == nxdVar.zza() && hxd.a.equals(nxdVar.zzb())) {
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
        return (this.a ^ 14552422) + (hxd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + hxd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final hxd zzb() {
        return hxd.a;
    }
}
