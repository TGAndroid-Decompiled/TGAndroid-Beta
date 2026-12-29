package defpackage;
public final class edg implements leg {
    public final byte a;

    public edg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return leg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof leg) {
                leg legVar = (leg) obj;
                if (this.a == legVar.zza() && feg.a.equals(legVar.zzb())) {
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
        return (this.a ^ 14552422) + (feg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + feg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final feg zzb() {
        return feg.a;
    }
}
