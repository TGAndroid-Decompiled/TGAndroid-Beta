package defpackage;
public final class qtg implements vvg {
    public final short a;

    public qtg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return vvg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof vvg) {
                vvg vvgVar = (vvg) obj;
                if (this.a == vvgVar.zza() && pvg.a.equals(vvgVar.zzb())) {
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
        return (this.a ^ 14552422) + (pvg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + pvg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final pvg zzb() {
        return pvg.a;
    }
}
