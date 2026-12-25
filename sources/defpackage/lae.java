package defpackage;
public final class lae implements tbe {
    public final byte a;

    public lae(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return tbe.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tbe) {
                tbe tbeVar = (tbe) obj;
                if (this.a == tbeVar.zza() && nbe.a.equals(tbeVar.zzb())) {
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
        return (this.a ^ 14552422) + (nbe.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + nbe.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final nbe zzb() {
        return nbe.a;
    }
}
