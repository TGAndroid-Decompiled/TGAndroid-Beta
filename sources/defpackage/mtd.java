package defpackage;
public final class mtd implements uud {
    public final byte a;

    public mtd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return uud.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof uud) {
                uud uudVar = (uud) obj;
                if (this.a == uudVar.zza() && oud.a.equals(uudVar.zzb())) {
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
        return (this.a ^ 14552422) + (oud.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + oud.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final oud zzb() {
        return oud.a;
    }
}
