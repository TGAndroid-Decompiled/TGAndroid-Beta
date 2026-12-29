package defpackage;
public final class bmg implements gog {
    public final short a;

    public bmg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return gog.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gog) {
                gog gogVar = (gog) obj;
                if (this.a == gogVar.zza() && aog.a.equals(gogVar.zzb())) {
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
        return (this.a ^ 14552422) + (aog.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + aog.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final aog zzb() {
        return aog.a;
    }
}
