package defpackage;
public final class ixb implements yj7 {
    public final long a;

    public ixb(long j) {
        this.a = j;
    }

    @Override
    public final dr4 a() {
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
        if (obj != null && ixb.class == obj.getClass() && this.a == ((ixb) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return rze.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(ix6 ix6Var) {
    }
}
