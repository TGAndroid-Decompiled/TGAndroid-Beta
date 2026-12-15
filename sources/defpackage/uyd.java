package defpackage;
public final class uyd implements c0e {
    public final byte a;

    public uyd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return c0e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c0e) {
                c0e c0eVar = (c0e) obj;
                if (this.a == c0eVar.zza() && wzd.a.equals(c0eVar.zzb())) {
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
        return (this.a ^ 14552422) + (wzd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + wzd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final wzd zzb() {
        return wzd.a;
    }
}
