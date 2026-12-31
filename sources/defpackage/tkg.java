package defpackage;
public final class tkg implements amg {
    public final byte a;

    public tkg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return amg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof amg) {
                amg amgVar = (amg) obj;
                if (this.a == amgVar.zza() && ulg.a.equals(amgVar.zzb())) {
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
        return (this.a ^ 14552422) + (ulg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ulg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ulg zzb() {
        return ulg.a;
    }
}
