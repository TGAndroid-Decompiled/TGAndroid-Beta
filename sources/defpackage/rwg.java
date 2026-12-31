package defpackage;
public final class rwg implements yxg {
    public final byte a;

    public rwg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return yxg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yxg) {
                yxg yxgVar = (yxg) obj;
                if (this.a == yxgVar.zza() && sxg.a.equals(yxgVar.zzb())) {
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
        return (this.a ^ 14552422) + (sxg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + sxg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final sxg zzb() {
        return sxg.a;
    }
}
