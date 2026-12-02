package defpackage;
public final class lrd implements qtd {
    public final short a;

    public lrd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return qtd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qtd) {
                qtd qtdVar = (qtd) obj;
                if (this.a == qtdVar.zza() && ktd.a.equals(qtdVar.zzb())) {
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
        return (this.a ^ 14552422) + (ktd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ktd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ktd zzb() {
        return ktd.a;
    }
}
