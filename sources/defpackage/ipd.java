package defpackage;
public final class ipd implements lqd {
    public final byte a;

    public ipd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return lqd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof lqd) {
                lqd lqdVar = (lqd) obj;
                if (this.a == lqdVar.zza() && dqd.a.equals(lqdVar.zzb())) {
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
        return (this.a ^ 14552422) + (dqd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + dqd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final dqd zzb() {
        return dqd.a;
    }
}
