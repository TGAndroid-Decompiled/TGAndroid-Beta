package defpackage;
public final class fed implements ifd {
    public final byte a;

    public fed(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ifd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ifd) {
                ifd ifdVar = (ifd) obj;
                if (this.a == ifdVar.zza() && afd.a.equals(ifdVar.zzb())) {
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
        return (this.a ^ 14552422) + (afd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + afd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final afd zzb() {
        return afd.a;
    }
}
