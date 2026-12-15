package defpackage;
public final class ko7 implements fm7 {
    public final long a;
    public final long b;
    public final long c;

    public ko7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final fs4 a() {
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
        if (!(obj instanceof ko7)) {
            return false;
        }
        ko7 ko7Var = (ko7) obj;
        if (this.a == ko7Var.a && this.b == ko7Var.b && this.c == ko7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = t3f.b(this.b);
        return t3f.b(this.c) + ((b + ((t3f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(nz6 nz6Var) {
    }
}
