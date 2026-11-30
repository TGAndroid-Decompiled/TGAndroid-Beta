package defpackage;
public final class qqd implements yrd {
    public final byte a;

    public qqd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return yrd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yrd) {
                yrd yrdVar = (yrd) obj;
                if (this.a == yrdVar.zza() && srd.a.equals(yrdVar.zzb())) {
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
        return (this.a ^ 14552422) + (srd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + srd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final srd zzb() {
        return srd.a;
    }
}
