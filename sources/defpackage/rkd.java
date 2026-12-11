package defpackage;
public final class rkd implements zld {
    public final byte a;

    public rkd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return zld.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zld) {
                zld zldVar = (zld) obj;
                if (this.a == zldVar.zza() && tld.a.equals(zldVar.zzb())) {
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
        return (this.a ^ 14552422) + (tld.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + tld.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final tld zzb() {
        return tld.a;
    }
}
