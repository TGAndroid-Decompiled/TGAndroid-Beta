package defpackage;
public final class dfd implements kgd {
    public final byte a;

    public dfd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return kgd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kgd) {
                kgd kgdVar = (kgd) obj;
                if (this.a == kgdVar.zza() && egd.a.equals(kgdVar.zzb())) {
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
        return (this.a ^ 14552422) + (egd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + egd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final egd zzb() {
        return egd.a;
    }
}
