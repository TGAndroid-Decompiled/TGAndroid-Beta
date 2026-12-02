package defpackage;
public final class mud implements uvd {
    public final byte a;

    public mud(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return uvd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof uvd) {
                uvd uvdVar = (uvd) obj;
                if (this.a == uvdVar.zza() && ovd.a.equals(uvdVar.zzb())) {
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
        return (this.a ^ 14552422) + (ovd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ovd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ovd zzb() {
        return ovd.a;
    }
}
