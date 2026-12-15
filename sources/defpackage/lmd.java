package defpackage;
public final class lmd implements snd {
    public final byte a;

    public lmd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return snd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof snd) {
                snd sndVar = (snd) obj;
                if (this.a == sndVar.zza() && mnd.a.equals(sndVar.zzb())) {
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
        return (this.a ^ 14552422) + (mnd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + mnd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final mnd zzb() {
        return mnd.a;
    }
}
