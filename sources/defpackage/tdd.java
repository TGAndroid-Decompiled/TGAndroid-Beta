package defpackage;
public final class tdd implements wed {
    public final byte a;

    public tdd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return wed.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wed) {
                wed wedVar = (wed) obj;
                if (this.a == wedVar.zza() && oed.a.equals(wedVar.zzb())) {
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
        return (this.a ^ 14552422) + (oed.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + oed.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final oed zzb() {
        return oed.a;
    }
}
