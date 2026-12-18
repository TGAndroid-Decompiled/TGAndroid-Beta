package defpackage;
public final class mwd implements nxd {
    public final byte a;

    public mwd(int i) {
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
                if (this.a == nxdVar.zza() && fxd.a.equals(nxdVar.zzb())) {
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
        return (this.a ^ 14552422) + (fxd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + fxd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final fxd zzb() {
        return fxd.a;
    }
}
