package defpackage;
public final class svd implements xxd {
    public final short a;

    public svd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return xxd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xxd) {
                xxd xxdVar = (xxd) obj;
                if (this.a == xxdVar.zza() && rxd.a.equals(xxdVar.zzb())) {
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
        return (this.a ^ 14552422) + (rxd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + rxd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final rxd zzb() {
        return rxd.a;
    }
}
