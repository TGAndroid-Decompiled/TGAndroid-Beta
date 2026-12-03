package defpackage;
public final class cm7 implements xj7 {
    public final long a;
    public final long b;
    public final long c;

    public cm7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final cr4 a() {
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
        if (!(obj instanceof cm7)) {
            return false;
        }
        cm7 cm7Var = (cm7) obj;
        if (this.a == cm7Var.a && this.b == cm7Var.b && this.c == cm7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = qze.b(this.b);
        return qze.b(this.c) + ((b + ((qze.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(hx6 hx6Var) {
    }
}
