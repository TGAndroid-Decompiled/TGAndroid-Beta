package defpackage;
public final class kqd implements qsd {
    public final short a;

    public kqd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return qsd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qsd) {
                qsd qsdVar = (qsd) obj;
                if (this.a == qsdVar.zza() && jsd.a.equals(qsdVar.zzb())) {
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
        return (this.a ^ 14552422) + (jsd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + jsd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final jsd zzb() {
        return jsd.a;
    }
}
