package defpackage;
public final class bo7 implements jm7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public bo7(long j, long j2, long j3, long j4, long j5) {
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
        if (obj != null && bo7.class == obj.getClass()) {
            bo7 bo7Var = (bo7) obj;
            if (this.a == bo7Var.a && this.b == bo7Var.b && this.c == bo7Var.c && this.d == bo7Var.d && this.e == bo7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int b = f4f.b(this.b);
        int b2 = f4f.b(this.c);
        int b3 = f4f.b(this.d);
        return f4f.b(this.e) + ((b3 + ((b2 + ((b + ((f4f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override
    public final void b(rz6 rz6Var) {
    }
}
