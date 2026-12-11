package defpackage;
public final class rtd implements wvd {
    public final short a;

    public rtd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return wvd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wvd) {
                wvd wvdVar = (wvd) obj;
                if (this.a == wvdVar.zza() && qvd.a.equals(wvdVar.zzb())) {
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
        return (this.a ^ 14552422) + (qvd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + qvd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final qvd zzb() {
        return qvd.a;
    }
}
