package defpackage;
public final class rxd implements syd {
    public final byte a;

    public rxd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return syd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof syd) {
                syd sydVar = (syd) obj;
                if (this.a == sydVar.zza() && kyd.a.equals(sydVar.zzb())) {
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
        return (this.a ^ 14552422) + (kyd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + kyd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final kyd zzb() {
        return kyd.a;
    }
}
