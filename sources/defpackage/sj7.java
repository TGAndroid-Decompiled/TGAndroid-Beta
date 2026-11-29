package defpackage;
public final class sj7 implements wh7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public sj7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final np4 a() {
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
        if (obj != null && sj7.class == obj.getClass()) {
            sj7 sj7Var = (sj7) obj;
            if (this.a == sj7Var.a && this.b == sj7Var.b && this.c == sj7Var.c && this.d == sj7Var.d && this.e == sj7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = dwe.b(this.b);
        int b2 = dwe.b(this.c);
        int b3 = dwe.b(this.d);
        return dwe.b(this.e) + ((b3 + ((b2 + ((b + ((dwe.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(jv6 jv6Var) {
    }
}
