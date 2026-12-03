package defpackage;
public final class krd implements ptd {
    public final short a;

    public krd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ptd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ptd) {
                ptd ptdVar = (ptd) obj;
                if (this.a == ptdVar.zza() && jtd.a.equals(ptdVar.zzb())) {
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
        return (this.a ^ 14552422) + (jtd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + jtd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final jtd zzb() {
        return jtd.a;
    }
}
