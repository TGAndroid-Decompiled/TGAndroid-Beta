package defpackage;
public final class pnd implements upd {
    public final short a;

    public pnd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return upd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof upd) {
                upd updVar = (upd) obj;
                if (this.a == updVar.zza() && opd.a.equals(updVar.zzb())) {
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
        return (this.a ^ 14552422) + (opd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + opd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final opd zzb() {
        return opd.a;
    }
}
