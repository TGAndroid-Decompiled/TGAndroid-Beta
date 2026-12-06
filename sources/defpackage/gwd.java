package defpackage;
public final class gwd implements oxd {
    public final byte a;

    public gwd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return oxd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof oxd) {
                oxd oxdVar = (oxd) obj;
                if (this.a == oxdVar.zza() && ixd.a.equals(oxdVar.zzb())) {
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
        return (this.a ^ 14552422) + (ixd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ixd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ixd zzb() {
        return ixd.a;
    }
}
