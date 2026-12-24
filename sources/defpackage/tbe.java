package defpackage;
public final class tbe implements bde {
    public final byte a;

    public tbe(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return bde.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bde) {
                bde bdeVar = (bde) obj;
                if (this.a == bdeVar.zza() && vce.a.equals(bdeVar.zzb())) {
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
        return (this.a ^ 14552422) + (vce.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + vce.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final vce zzb() {
        return vce.a;
    }
}
