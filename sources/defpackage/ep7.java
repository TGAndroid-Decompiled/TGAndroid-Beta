package defpackage;
public final class ep7 implements mn7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ep7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override
    public final et4 a() {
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
        if (obj != null && ep7.class == obj.getClass()) {
            ep7 ep7Var = (ep7) obj;
            if (this.a == ep7Var.a && this.b == ep7Var.b && this.c == ep7Var.c && this.d == ep7Var.d && this.e == ep7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = yuh.b(this.b);
        int b2 = yuh.b(this.c);
        int b3 = yuh.b(this.d);
        return yuh.b(this.e) + ((b3 + ((b2 + ((b + ((yuh.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(a17 a17Var) {
    }
}
