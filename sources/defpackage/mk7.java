package defpackage;
public final class mk7 implements di7 {
    public final long a;
    public final long b;
    public final long c;

    public mk7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final np4 a() {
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
        if (!(obj instanceof mk7)) {
            return false;
        }
        mk7 mk7Var = (mk7) obj;
        if (this.a == mk7Var.a && this.b == mk7Var.b && this.c == mk7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = pxe.b(this.b);
        return pxe.b(this.c) + ((b + ((pxe.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(rv6 rv6Var) {
    }
}
