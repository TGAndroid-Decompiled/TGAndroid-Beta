package defpackage;
public final class ntd implements vud {
    public final byte a;

    public ntd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return vud.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof vud) {
                vud vudVar = (vud) obj;
                if (this.a == vudVar.zza() && pud.a.equals(vudVar.zzb())) {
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
        return (this.a ^ 14552422) + (pud.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + pud.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final pud zzb() {
        return pud.a;
    }
}
