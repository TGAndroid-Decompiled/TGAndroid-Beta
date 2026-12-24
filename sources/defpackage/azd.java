package defpackage;
public final class azd implements b0e {
    public final byte a;

    public azd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return b0e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b0e) {
                b0e b0eVar = (b0e) obj;
                if (this.a == b0eVar.zza() && tzd.a.equals(b0eVar.zzb())) {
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
        return (this.a ^ 14552422) + (tzd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + tzd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final tzd zzb() {
        return tzd.a;
    }
}
