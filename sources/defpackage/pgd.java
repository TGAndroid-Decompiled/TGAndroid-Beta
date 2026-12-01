package defpackage;
public final class pgd implements shd {
    public final byte a;

    public pgd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return shd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof shd) {
                shd shdVar = (shd) obj;
                if (this.a == shdVar.zza() && khd.a.equals(shdVar.zzb())) {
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
        return (this.a ^ 14552422) + (khd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + khd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final khd zzb() {
        return khd.a;
    }
}
