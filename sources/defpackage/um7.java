package defpackage;
public final class um7 implements pk7 {
    public final long a;
    public final long b;
    public final long c;

    public um7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final or4 a() {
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
        if (!(obj instanceof um7)) {
            return false;
        }
        um7 um7Var = (um7) obj;
        if (this.a == um7Var.a && this.b == um7Var.b && this.c == um7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = l1f.b(this.b);
        return l1f.b(this.c) + ((b + ((l1f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(zx6 zx6Var) {
    }
}
