package defpackage;
public final class amd implements dnd {
    public final byte a;

    public amd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return dnd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dnd) {
                dnd dndVar = (dnd) obj;
                if (this.a == dndVar.zza() && vmd.a.equals(dndVar.zzb())) {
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
        return (this.a ^ 14552422) + (vmd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + vmd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final vmd zzb() {
        return vmd.a;
    }
}
