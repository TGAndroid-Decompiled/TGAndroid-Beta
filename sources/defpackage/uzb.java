package defpackage;
public final class uzb implements il7 {
    public final long a;

    public uzb(long j) {
        this.a = j;
    }

    @Override
    public final sr4 a() {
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
        if (obj != null && uzb.class == obj.getClass() && this.a == ((uzb) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return z1f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(sy6 sy6Var) {
    }
}
