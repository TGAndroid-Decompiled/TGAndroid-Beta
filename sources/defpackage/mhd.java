package defpackage;
public final class mhd implements tid {
    public final byte a;

    public mhd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return tid.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tid) {
                tid tidVar = (tid) obj;
                if (this.a == tidVar.zza() && nid.a.equals(tidVar.zzb())) {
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
        return (this.a ^ 14552422) + (nid.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + nid.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final nid zzb() {
        return nid.a;
    }
}
