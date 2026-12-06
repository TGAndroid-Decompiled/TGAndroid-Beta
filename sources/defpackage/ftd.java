package defpackage;
public final class ftd implements kvd {
    public final short a;

    public ftd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return kvd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kvd) {
                kvd kvdVar = (kvd) obj;
                if (this.a == kvdVar.zza() && evd.a.equals(kvdVar.zzb())) {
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
        return (this.a ^ 14552422) + (evd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + evd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final evd zzb() {
        return evd.a;
    }
}
