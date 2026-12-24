package defpackage;
public final class s8e implements xae {
    public final short a;

    public s8e(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return xae.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xae) {
                xae xaeVar = (xae) obj;
                if (this.a == xaeVar.zza() && rae.a.equals(xaeVar.zzb())) {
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
        return (this.a ^ 14552422) + (rae.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + rae.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final rae zzb() {
        return rae.a;
    }
}
