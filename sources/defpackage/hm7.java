package defpackage;
public final class hm7 implements pk7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public hm7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final or4 a() {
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
        if (obj != null && hm7.class == obj.getClass()) {
            hm7 hm7Var = (hm7) obj;
            if (this.a == hm7Var.a && this.b == hm7Var.b && this.c == hm7Var.c && this.d == hm7Var.d && this.e == hm7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = l1f.b(this.b);
        int b2 = l1f.b(this.c);
        int b3 = l1f.b(this.d);
        return l1f.b(this.e) + ((b3 + ((b2 + ((b + ((l1f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(zx6 zx6Var) {
    }
}
