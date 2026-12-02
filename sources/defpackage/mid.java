package defpackage;
public final class mid implements tjd {
    public final byte a;

    public mid(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return tjd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tjd) {
                tjd tjdVar = (tjd) obj;
                if (this.a == tjdVar.zza() && njd.a.equals(tjdVar.zzb())) {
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
        return (this.a ^ 14552422) + (njd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + njd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final njd zzb() {
        return njd.a;
    }
}
