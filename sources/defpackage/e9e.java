package defpackage;
public final class e9e implements mae {
    public final byte a;

    public e9e(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return mae.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mae) {
                mae maeVar = (mae) obj;
                if (this.a == maeVar.zza() && gae.a.equals(maeVar.zzb())) {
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
        return (this.a ^ 14552422) + (gae.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + gae.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final gae zzb() {
        return gae.a;
    }
}
