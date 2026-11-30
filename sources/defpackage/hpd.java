package defpackage;
public final class hpd implements mrd {
    public final short a;

    public hpd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return mrd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mrd) {
                mrd mrdVar = (mrd) obj;
                if (this.a == mrdVar.zza() && grd.a.equals(mrdVar.zzb())) {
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
        return (this.a ^ 14552422) + (grd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + grd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final grd zzb() {
        return grd.a;
    }
}
