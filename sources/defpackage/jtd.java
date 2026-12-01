package defpackage;
public final class jtd implements rud {
    public final byte a;

    public jtd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return rud.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rud) {
                rud rudVar = (rud) obj;
                if (this.a == rudVar.zza() && lud.a.equals(rudVar.zzb())) {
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
        return (this.a ^ 14552422) + (lud.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + lud.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final lud zzb() {
        return lud.a;
    }
}
