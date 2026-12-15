package defpackage;
public final class nld implements qmd {
    public final byte a;

    public nld(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return qmd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qmd) {
                qmd qmdVar = (qmd) obj;
                if (this.a == qmdVar.zza() && imd.a.equals(qmdVar.zzb())) {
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
        return (this.a ^ 14552422) + (imd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + imd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final imd zzb() {
        return imd.a;
    }
}
