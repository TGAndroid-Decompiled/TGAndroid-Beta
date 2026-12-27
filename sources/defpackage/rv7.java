package defpackage;
public final class rv7 implements kt7 {
    public final long a;
    public final long b;
    public final long c;

    public rv7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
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
        if (!(obj instanceof rv7)) {
            return false;
        }
        rv7 rv7Var = (rv7) obj;
        if (this.a == rv7Var.a && this.b == rv7Var.b && this.c == rv7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = q0h.b(this.b);
        return q0h.b(this.c) + ((b + ((q0h.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public rv7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final void b(r67 r67Var) {
    }
}
