package defpackage;
public final class red implements yfd {
    public final byte a;

    public red(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return yfd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yfd) {
                yfd yfdVar = (yfd) obj;
                if (this.a == yfdVar.zza() && sfd.a.equals(yfdVar.zzb())) {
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
        return (this.a ^ 14552422) + (sfd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + sfd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final sfd zzb() {
        return sfd.a;
    }
}
