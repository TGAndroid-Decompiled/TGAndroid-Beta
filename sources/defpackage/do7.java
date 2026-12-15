package defpackage;
public final class do7 implements lm7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public do7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final is4 a() {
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
        if (obj != null && do7.class == obj.getClass()) {
            do7 do7Var = (do7) obj;
            if (this.a == do7Var.a && this.b == do7Var.b && this.c == do7Var.c && this.d == do7Var.d && this.e == do7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = h4f.b(this.b);
        int b2 = h4f.b(this.c);
        int b3 = h4f.b(this.d);
        return h4f.b(this.e) + ((b3 + ((b2 + ((b + ((h4f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(tz6 tz6Var) {
    }
}
