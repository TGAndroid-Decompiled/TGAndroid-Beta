package defpackage;
public final class ut7 implements cs7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ut7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final ew4 a() {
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
        if (obj != null && ut7.class == obj.getClass()) {
            ut7 ut7Var = (ut7) obj;
            if (this.a == ut7Var.a && this.b == ut7Var.b && this.c == ut7Var.c && this.d == ut7Var.d && this.e == ut7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = tef.b(this.b);
        int b2 = tef.b(this.c);
        int b3 = tef.b(this.d);
        return tef.b(this.e) + ((b3 + ((b2 + ((b + ((tef.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(m57 m57Var) {
    }
}
