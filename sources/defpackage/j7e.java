package defpackage;
public final class j7e implements o9e {
    public final short a;

    public j7e(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return o9e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o9e) {
                o9e o9eVar = (o9e) obj;
                if (this.a == o9eVar.zza() && i9e.a.equals(o9eVar.zzb())) {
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
        return (this.a ^ 14552422) + (i9e.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + i9e.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final i9e zzb() {
        return i9e.a;
    }
}
