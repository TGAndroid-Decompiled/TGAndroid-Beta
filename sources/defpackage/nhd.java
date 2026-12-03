package defpackage;
public final class nhd implements qid {
    public final byte a;

    public nhd(int i) {
        this.a = i;
    }

    @Override
    public final Class annotationType() {
        return qid.class;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qid) {
                qid qidVar = (qid) obj;
                if (this.a == qidVar.zza() && iid.a.equals(qidVar.zzb())) {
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
        return (this.a ^ 14552422) + (iid.a.hashCode() ^ 2041407134);
    }

    @Override
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + iid.a + ')';
    }

    @Override
    public final int zza() {
        return this.a;
    }

    @Override
    public final iid zzb() {
        return iid.a;
    }
}
