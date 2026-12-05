package defpackage;
public final class akd implements ild {
    public final byte a;

    public akd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ild.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ild) {
                ild ildVar = (ild) obj;
                if (this.a == ildVar.zza() && cld.a.equals(ildVar.zzb())) {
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
        return (this.a ^ 14552422) + (cld.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + cld.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final cld zzb() {
        return cld.a;
    }
}
