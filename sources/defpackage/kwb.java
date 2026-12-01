package defpackage;
public final class kwb implements dj7 {
    public final long a;

    public kwb(long j) {
        this.a = j;
    }

    @Override
    public final jq4 a() {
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
        if (obj != null && kwb.class == obj.getClass() && this.a == ((kwb) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return pye.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(ow6 ow6Var) {
    }
}
