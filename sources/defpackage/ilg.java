package defpackage;
public final class ilg implements qmg {
    public final byte a;

    public ilg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return qmg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qmg) {
                qmg qmgVar = (qmg) obj;
                if (this.a == qmgVar.zza() && kmg.a.equals(qmgVar.zzb())) {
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
        return (this.a ^ 14552422) + (kmg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + kmg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final kmg zzb() {
        return kmg.a;
    }
}
