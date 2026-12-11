package defpackage;
public final class tjd implements wkd {
    public final byte a;

    public tjd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return wkd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wkd) {
                wkd wkdVar = (wkd) obj;
                if (this.a == wkdVar.zza() && okd.a.equals(wkdVar.zzb())) {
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
        return (this.a ^ 14552422) + (okd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + okd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final okd zzb() {
        return okd.a;
    }
}
