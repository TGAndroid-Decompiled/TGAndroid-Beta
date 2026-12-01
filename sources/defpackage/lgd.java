package defpackage;
public final class lgd implements ohd {
    public final byte a;

    public lgd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ohd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ohd) {
                ohd ohdVar = (ohd) obj;
                if (this.a == ohdVar.zza() && ghd.a.equals(ohdVar.zzb())) {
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
        return (this.a ^ 14552422) + (ghd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ghd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ghd zzb() {
        return ghd.a;
    }
}
