package defpackage;
public final class nyd implements uzd {
    public final byte a;

    public nyd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return uzd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof uzd) {
                uzd uzdVar = (uzd) obj;
                if (this.a == uzdVar.zza() && ozd.a.equals(uzdVar.zzb())) {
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
        return (this.a ^ 14552422) + (ozd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ozd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ozd zzb() {
        return ozd.a;
    }
}
