package defpackage;
public final class ao7 implements vl7 {
    public final long a;
    public final long b;
    public final long c;

    public ao7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final ur4 a() {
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
        if (!(obj instanceof ao7)) {
            return false;
        }
        ao7 ao7Var = (ao7) obj;
        if (this.a == ao7Var.a && this.b == ao7Var.b && this.c == ao7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = i2f.b(this.b);
        return i2f.b(this.c) + ((b + ((i2f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(ez6 ez6Var) {
    }
}
