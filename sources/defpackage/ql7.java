package defpackage;
public final class ql7 implements yj7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ql7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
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
        if (obj != null && ql7.class == obj.getClass()) {
            ql7 ql7Var = (ql7) obj;
            if (this.a == ql7Var.a && this.b == ql7Var.b && this.c == ql7Var.c && this.d == ql7Var.d && this.e == ql7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = rze.b(this.b);
        int b2 = rze.b(this.c);
        int b3 = rze.b(this.d);
        return rze.b(this.e) + ((b3 + ((b2 + ((b + ((rze.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(ix6 ix6Var) {
    }
}
