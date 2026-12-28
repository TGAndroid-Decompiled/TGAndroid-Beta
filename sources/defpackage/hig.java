package defpackage;
public final class hig implements mkg {
    public final short a;

    public hig(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return mkg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mkg) {
                mkg mkgVar = (mkg) obj;
                if (this.a == mkgVar.zza() && gkg.a.equals(mkgVar.zzb())) {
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
        return (this.a ^ 14552422) + (gkg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + gkg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final gkg zzb() {
        return gkg.a;
    }
}
