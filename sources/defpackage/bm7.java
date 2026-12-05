package defpackage;
public final class bm7 implements jk7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public bm7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final mr4 a() {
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
        if (obj != null && bm7.class == obj.getClass()) {
            bm7 bm7Var = (bm7) obj;
            if (this.a == bm7Var.a && this.b == bm7Var.b && this.c == bm7Var.c && this.d == bm7Var.d && this.e == bm7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = h1f.b(this.b);
        int b2 = h1f.b(this.c);
        int b3 = h1f.b(this.d);
        return h1f.b(this.e) + ((b3 + ((b2 + ((b + ((h1f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(tx6 tx6Var) {
    }
}
