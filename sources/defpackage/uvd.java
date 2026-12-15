package defpackage;
public final class uvd implements zxd {
    public final short a;

    public uvd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return zxd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zxd) {
                zxd zxdVar = (zxd) obj;
                if (this.a == zxdVar.zza() && txd.a.equals(zxdVar.zzb())) {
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
        return (this.a ^ 14552422) + (txd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + txd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final txd zzb() {
        return txd.a;
    }
}
