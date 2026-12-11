package defpackage;
public final class nn7 implements il7 {
    public final long a;
    public final long b;
    public final long c;

    public nn7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final sr4 a() {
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
        if (!(obj instanceof nn7)) {
            return false;
        }
        nn7 nn7Var = (nn7) obj;
        if (this.a == nn7Var.a && this.b == nn7Var.b && this.c == nn7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = z1f.b(this.b);
        return z1f.b(this.c) + ((b + ((z1f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(sy6 sy6Var) {
    }
}
