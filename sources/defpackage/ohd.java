package defpackage;
public final class ohd implements rid {
    public final byte a;

    public ohd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return rid.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rid) {
                rid ridVar = (rid) obj;
                if (this.a == ridVar.zza() && jid.a.equals(ridVar.zzb())) {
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
        return (this.a ^ 14552422) + (jid.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + jid.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final jid zzb() {
        return jid.a;
    }
}
