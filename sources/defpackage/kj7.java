package defpackage;
public final class kj7 implements ah7 {
    public final long a;
    public final long b;
    public final long c;

    public kj7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final ip4 a() {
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
        if (!(obj instanceof kj7)) {
            return false;
        }
        kj7 kj7Var = (kj7) obj;
        if (this.a == kj7Var.a && this.b == kj7Var.b && this.c == kj7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = qve.b(this.b);
        return qve.b(this.c) + ((b + ((qve.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(pu6 pu6Var) {
    }
}
