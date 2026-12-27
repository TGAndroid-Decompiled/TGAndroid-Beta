package defpackage;
public final class djf implements kkf {
    public final byte a;

    public djf(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return kkf.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kkf) {
                kkf kkfVar = (kkf) obj;
                if (this.a == kkfVar.zza() && ekf.a.equals(kkfVar.zzb())) {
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
        return (this.a ^ 14552422) + (ekf.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ekf.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ekf zzb() {
        return ekf.a;
    }
}
