package defpackage;
public final class lid implements sjd {
    public final byte a;

    public lid(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return sjd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sjd) {
                sjd sjdVar = (sjd) obj;
                if (this.a == sjdVar.zza() && mjd.a.equals(sjdVar.zzb())) {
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
        return (this.a ^ 14552422) + (mjd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + mjd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final mjd zzb() {
        return mjd.a;
    }
}
