package defpackage;
public final class pl7 implements xj7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public pl7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final cr4 a() {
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
        if (obj != null && pl7.class == obj.getClass()) {
            pl7 pl7Var = (pl7) obj;
            if (this.a == pl7Var.a && this.b == pl7Var.b && this.c == pl7Var.c && this.d == pl7Var.d && this.e == pl7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = qze.b(this.b);
        int b2 = qze.b(this.c);
        int b3 = qze.b(this.d);
        return qze.b(this.e) + ((b3 + ((b2 + ((b + ((qze.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(hx6 hx6Var) {
    }
}
