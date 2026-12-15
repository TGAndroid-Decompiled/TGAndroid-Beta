package defpackage;
public final class no7 implements im7 {
    public final long a;
    public final long b;
    public final long c;

    public no7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final hs4 a() {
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
        if (!(obj instanceof no7)) {
            return false;
        }
        no7 no7Var = (no7) obj;
        if (this.a == no7Var.a && this.b == no7Var.b && this.c == no7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = d4f.b(this.b);
        return d4f.b(this.c) + ((b + ((d4f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(qz6 qz6Var) {
    }
}
