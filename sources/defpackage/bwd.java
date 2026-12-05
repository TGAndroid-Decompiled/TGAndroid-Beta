package defpackage;
public final class bwd implements jxd {
    public final byte a;

    public bwd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return jxd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jxd) {
                jxd jxdVar = (jxd) obj;
                if (this.a == jxdVar.zza() && dxd.a.equals(jxdVar.zzb())) {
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
        return (this.a ^ 14552422) + (dxd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + dxd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final dxd zzb() {
        return dxd.a;
    }
}
