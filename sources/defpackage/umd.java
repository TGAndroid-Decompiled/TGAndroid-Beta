package defpackage;
public final class umd implements bod {
    public final byte a;

    public umd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return bod.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bod) {
                bod bodVar = (bod) obj;
                if (this.a == bodVar.zza() && vnd.a.equals(bodVar.zzb())) {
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
        return (this.a ^ 14552422) + (vnd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + vnd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final vnd zzb() {
        return vnd.a;
    }
}
