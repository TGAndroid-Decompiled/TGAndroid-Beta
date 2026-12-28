package defpackage;
public final class oo7 implements hm7 {
    public final long a;
    public final long b;
    public final long c;

    public oo7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    @Override
    public final dt4 a() {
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
        if (!(obj instanceof oo7)) {
            return false;
        }
        oo7 oo7Var = (oo7) obj;
        if (this.a == oo7Var.a && this.b == oo7Var.b && this.c == oo7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = frh.b(this.b);
        return frh.b(this.c) + ((b + ((frh.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public oo7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final void b(tz6 tz6Var) {
    }
}
