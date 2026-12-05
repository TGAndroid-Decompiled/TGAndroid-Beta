package defpackage;
public final class om7 implements jk7 {
    public final long a;
    public final long b;
    public final long c;

    public om7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final mr4 a() {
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
        if (!(obj instanceof om7)) {
            return false;
        }
        om7 om7Var = (om7) obj;
        if (this.a == om7Var.a && this.b == om7Var.b && this.c == om7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = h1f.b(this.b);
        return h1f.b(this.c) + ((b + ((h1f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(tx6 tx6Var) {
    }
}
