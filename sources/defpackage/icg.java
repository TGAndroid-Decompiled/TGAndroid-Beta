package defpackage;
public final class icg implements jdg {
    public final byte a;

    public icg(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return jdg.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jdg) {
                jdg jdgVar = (jdg) obj;
                if (this.a == jdgVar.zza() && bdg.a.equals(jdgVar.zzb())) {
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
        return (this.a ^ 14552422) + (bdg.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + bdg.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final bdg zzb() {
        return bdg.a;
    }
}
