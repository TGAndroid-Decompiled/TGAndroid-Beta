package defpackage;
public final class mme implements hm7 {
    public final long a;

    public mme(long j) {
        this.a = j;
    }

    @Override
    public final dt4 a() {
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
        if (obj != null && mme.class == obj.getClass() && this.a == ((mme) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return frh.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(tz6 tz6Var) {
    }
}
