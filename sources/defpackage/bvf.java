package defpackage;
public final class bvf implements jwf {
    public final byte a;

    public bvf(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return jwf.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jwf) {
                jwf jwfVar = (jwf) obj;
                if (this.a == jwfVar.zza() && dwf.a.equals(jwfVar.zzb())) {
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
        return (this.a ^ 14552422) + (dwf.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + dwf.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final dwf zzb() {
        return dwf.a;
    }
}
