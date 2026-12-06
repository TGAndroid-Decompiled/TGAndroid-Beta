package defpackage;
public final class ijd implements lkd {
    public final byte a;

    public ijd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return lkd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof lkd) {
                lkd lkdVar = (lkd) obj;
                if (this.a == lkdVar.zza() && dkd.a.equals(lkdVar.zzb())) {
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
        return (this.a ^ 14552422) + (dkd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + dkd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final dkd zzb() {
        return dkd.a;
    }
}
