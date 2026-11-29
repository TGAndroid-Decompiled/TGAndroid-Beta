package defpackage;
public final class bod implements gqd {
    public final short a;

    public bod(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return gqd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gqd) {
                gqd gqdVar = (gqd) obj;
                if (this.a == gqdVar.zza() && aqd.a.equals(gqdVar.zzb())) {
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
        return (this.a ^ 14552422) + (aqd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + aqd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final aqd zzb() {
        return aqd.a;
    }
}
