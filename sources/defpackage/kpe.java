package defpackage;
public final class kpe implements mn7 {
    public final long a;

    public kpe(long j) {
        this.a = j;
    }

    @Override
    public final et4 a() {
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
        if (obj != null && kpe.class == obj.getClass() && this.a == ((kpe) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return yuh.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(a17 a17Var) {
    }
}
