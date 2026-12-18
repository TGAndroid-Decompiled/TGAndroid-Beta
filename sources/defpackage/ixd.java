package defpackage;
public final class ixd implements pyd {
    public final byte a;

    public ixd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return pyd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof pyd) {
                pyd pydVar = (pyd) obj;
                if (this.a == pydVar.zza() && jyd.a.equals(pydVar.zzb())) {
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
        return (this.a ^ 14552422) + (jyd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + jyd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final jyd zzb() {
        return jyd.a;
    }
}
