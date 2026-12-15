package defpackage;
public final class ao7 implements im7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ao7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final hs4 a() {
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
        if (obj != null && ao7.class == obj.getClass()) {
            ao7 ao7Var = (ao7) obj;
            if (this.a == ao7Var.a && this.b == ao7Var.b && this.c == ao7Var.c && this.d == ao7Var.d && this.e == ao7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = d4f.b(this.b);
        int b2 = d4f.b(this.c);
        int b3 = d4f.b(this.d);
        return d4f.b(this.e) + ((b3 + ((b2 + ((b + ((d4f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(qz6 qz6Var) {
    }
}
