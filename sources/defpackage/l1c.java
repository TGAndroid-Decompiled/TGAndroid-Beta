package defpackage;
public final class l1c implements fm7 {
    public final long a;

    public l1c(long j) {
        this.a = j;
    }

    @Override
    public final fs4 a() {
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
        if (obj != null && l1c.class == obj.getClass() && this.a == ((l1c) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return t3f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(nz6 nz6Var) {
    }
}
