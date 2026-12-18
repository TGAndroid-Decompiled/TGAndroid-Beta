package defpackage;
public final class d6e implements i8e {
    public final short a;

    public d6e(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return i8e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof i8e) {
                i8e i8eVar = (i8e) obj;
                if (this.a == i8eVar.zza() && c8e.a.equals(i8eVar.zzb())) {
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
        return (this.a ^ 14552422) + (c8e.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + c8e.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final c8e zzb() {
        return c8e.a;
    }
}
