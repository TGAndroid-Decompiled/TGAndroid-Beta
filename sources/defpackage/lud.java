package defpackage;
public final class lud implements tvd {
    public final byte a;

    public lud(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return tvd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tvd) {
                tvd tvdVar = (tvd) obj;
                if (this.a == tvdVar.zza() && nvd.a.equals(tvdVar.zzb())) {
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
        return (this.a ^ 14552422) + (nvd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + nvd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final nvd zzb() {
        return nvd.a;
    }
}
