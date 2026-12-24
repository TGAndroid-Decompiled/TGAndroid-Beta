package defpackage;
public final class i2e implements q3e {
    public final byte a;

    public i2e(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return q3e.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof q3e) {
                q3e q3eVar = (q3e) obj;
                if (this.a == q3eVar.zza() && k3e.a.equals(q3eVar.zzb())) {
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
        return (this.a ^ 14552422) + (k3e.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + k3e.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final k3e zzb() {
        return k3e.a;
    }
}
