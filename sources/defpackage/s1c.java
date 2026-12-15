package defpackage;
public final class s1c implements im7 {
    public final long a;

    public s1c(long j) {
        this.a = j;
    }

    @Override
    public final hs4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s1c.class == obj.getClass() && this.a == ((s1c) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return d4f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(qz6 qz6Var) {
    }
}
