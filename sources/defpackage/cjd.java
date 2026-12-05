package defpackage;
public final class cjd implements fkd {
    public final byte a;

    public cjd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return fkd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fkd) {
                fkd fkdVar = (fkd) obj;
                if (this.a == fkdVar.zza() && xjd.a.equals(fkdVar.zzb())) {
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
        return (this.a ^ 14552422) + (xjd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + xjd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final xjd zzb() {
        return xjd.a;
    }
}
