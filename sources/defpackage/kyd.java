package defpackage;
public final class kyd implements szd {
    public final byte a;

    public kyd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return szd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof szd) {
                szd szdVar = (szd) obj;
                if (this.a == szdVar.zza() && mzd.a.equals(szdVar.zzb())) {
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
        return (this.a ^ 14552422) + (mzd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + mzd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final mzd zzb() {
        return mzd.a;
    }
}
