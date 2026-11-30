package defpackage;
public final class lfd implements ogd {
    public final byte a;

    public lfd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return ogd.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ogd) {
                ogd ogdVar = (ogd) obj;
                if (this.a == ogdVar.zza() && ggd.a.equals(ogdVar.zzb())) {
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
        return (this.a ^ 14552422) + (ggd.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + ggd.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final ggd zzb() {
        return ggd.a;
    }
}
