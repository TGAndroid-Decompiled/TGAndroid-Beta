package defpackage;
public final class cv7 implements kt7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public cv7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final cx4 a() {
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
        if (obj != null && cv7.class == obj.getClass()) {
            cv7 cv7Var = (cv7) obj;
            if (this.a == cv7Var.a && this.b == cv7Var.b && this.c == cv7Var.c && this.d == cv7Var.d && this.e == cv7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = q0h.b(this.b);
        int b2 = q0h.b(this.c);
        int b3 = q0h.b(this.d);
        return q0h.b(this.e) + ((b3 + ((b2 + ((b + ((q0h.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(r67 r67Var) {
    }
}
