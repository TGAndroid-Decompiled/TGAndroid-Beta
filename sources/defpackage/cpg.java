package defpackage;
public final class cpg implements kqg {
    public final byte a;

    public cpg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return kqg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kqg) {
                kqg kqgVar = (kqg) obj;
                if (this.a == kqgVar.zza() && eqg.a.equals(kqgVar.zzb())) {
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
        return (this.a ^ 14552422) + (eqg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + eqg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final eqg zzb() {
        return eqg.a;
    }
}
