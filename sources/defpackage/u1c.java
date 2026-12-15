package defpackage;
public final class u1c implements jm7 {
    public final long a;

    public u1c(long j) {
        this.a = j;
    }

    @Override
    public final is4 a() {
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
        if (obj != null && u1c.class == obj.getClass() && this.a == ((u1c) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return f4f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(rz6 rz6Var) {
    }
}
