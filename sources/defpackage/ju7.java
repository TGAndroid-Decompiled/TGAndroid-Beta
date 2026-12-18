package defpackage;
public final class ju7 implements cs7 {
    public final long a;
    public final long b;
    public final long c;

    public ju7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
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
        if (!(obj instanceof ju7)) {
            return false;
        }
        ju7 ju7Var = (ju7) obj;
        if (this.a == ju7Var.a && this.b == ju7Var.b && this.c == ju7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = tef.b(this.b);
        return tef.b(this.c) + ((b + ((tef.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public ju7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final void b(m57 m57Var) {
    }
}
