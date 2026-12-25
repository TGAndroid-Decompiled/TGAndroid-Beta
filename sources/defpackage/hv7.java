package defpackage;
public final class hv7 implements at7 {
    public final long a;
    public final long b;
    public final long c;

    public hv7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    @Override
    public final gx4 a() {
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
        if (!(obj instanceof hv7)) {
            return false;
        }
        hv7 hv7Var = (hv7) obj;
        if (this.a == hv7Var.a && this.b == hv7Var.b && this.c == hv7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = bgf.b(this.b);
        return bgf.b(this.c) + ((b + ((bgf.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public hv7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final void b(j67 j67Var) {
    }
}
