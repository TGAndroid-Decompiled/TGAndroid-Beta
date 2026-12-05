package defpackage;
public final class atd implements fvd {
    public final short a;

    public atd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return fvd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fvd) {
                fvd fvdVar = (fvd) obj;
                if (this.a == fvdVar.zza() && zud.a.equals(fvdVar.zzb())) {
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
        return (this.a ^ 14552422) + (zud.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + zud.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final zud zzb() {
        return zud.a;
    }
}
