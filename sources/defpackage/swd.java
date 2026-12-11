package defpackage;
public final class swd implements ayd {
    public final byte a;

    public swd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ayd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ayd) {
                ayd aydVar = (ayd) obj;
                if (this.a == aydVar.zza() && uxd.a.equals(aydVar.zzb())) {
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
        return (this.a ^ 14552422) + (uxd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + uxd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final uxd zzb() {
        return uxd.a;
    }
}
