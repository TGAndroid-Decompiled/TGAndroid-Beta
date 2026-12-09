package defpackage;
public final class nn7 implements vl7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public nn7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final ur4 a() {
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
        if (obj != null && nn7.class == obj.getClass()) {
            nn7 nn7Var = (nn7) obj;
            if (this.a == nn7Var.a && this.b == nn7Var.b && this.c == nn7Var.c && this.d == nn7Var.d && this.e == nn7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = i2f.b(this.b);
        int b2 = i2f.b(this.c);
        int b3 = i2f.b(this.d);
        return i2f.b(this.e) + ((b3 + ((b2 + ((b + ((i2f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(ez6 ez6Var) {
    }
}
