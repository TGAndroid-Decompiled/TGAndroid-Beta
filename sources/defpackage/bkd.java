package defpackage;
public final class bkd implements eld {
    public final byte a;

    public bkd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return eld.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof eld) {
                eld eldVar = (eld) obj;
                if (this.a == eldVar.zza() && wkd.a.equals(eldVar.zzb())) {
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
        return (this.a ^ 14552422) + (wkd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + wkd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final wkd zzb() {
        return wkd.a;
    }
}
