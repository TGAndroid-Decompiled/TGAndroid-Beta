package defpackage;
public final class nwb implements ej7 {
    public final long a;

    public nwb(long j) {
        this.a = j;
    }

    @Override
    public final kq4 a() {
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
        if (obj != null && nwb.class == obj.getClass() && this.a == ((nwb) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return sye.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(pw6 pw6Var) {
    }
}
