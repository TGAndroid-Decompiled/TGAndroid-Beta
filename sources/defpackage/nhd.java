package defpackage;
public final class nhd implements uid {
    public final byte a;

    public nhd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return uid.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof uid) {
                uid uidVar = (uid) obj;
                if (this.a == uidVar.zza() && oid.a.equals(uidVar.zzb())) {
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
        return (this.a ^ 14552422) + (oid.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + oid.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final oid zzb() {
        return oid.a;
    }
}
