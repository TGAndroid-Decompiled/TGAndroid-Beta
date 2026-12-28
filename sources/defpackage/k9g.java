package defpackage;
public final class k9g implements rag {
    public final byte a;

    public k9g(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return rag.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rag) {
                rag ragVar = (rag) obj;
                if (this.a == ragVar.zza() && lag.a.equals(ragVar.zzb())) {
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
        return (this.a ^ 14552422) + (lag.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + lag.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final lag zzb() {
        return lag.a;
    }
}
