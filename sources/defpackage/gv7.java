package defpackage;
public final class gv7 implements ot7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public gv7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final ix4 a() {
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
        if (obj != null && gv7.class == obj.getClass()) {
            gv7 gv7Var = (gv7) obj;
            if (this.a == gv7Var.a && this.b == gv7Var.b && this.c == gv7Var.c && this.d == gv7Var.d && this.e == gv7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = ghf.b(this.b);
        int b2 = ghf.b(this.c);
        int b3 = ghf.b(this.d);
        return ghf.b(this.e) + ((b3 + ((b2 + ((b + ((ghf.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(y67 y67Var) {
    }
}
