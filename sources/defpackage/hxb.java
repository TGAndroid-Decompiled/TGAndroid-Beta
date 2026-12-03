package defpackage;
public final class hxb implements yj7 {
    public final long a;

    public hxb(long j) {
        this.a = j;
    }

    @Override
    public final er4 a() {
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
        if (obj != null && hxb.class == obj.getClass() && this.a == ((hxb) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return qze.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(jx6 jx6Var) {
    }
}
