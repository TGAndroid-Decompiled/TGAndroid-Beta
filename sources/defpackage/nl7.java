package defpackage;
public final class nl7 implements ej7 {
    public final long a;
    public final long b;
    public final long c;

    public nl7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final jq4 a() {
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
        if (!(obj instanceof nl7)) {
            return false;
        }
        nl7 nl7Var = (nl7) obj;
        if (this.a == nl7Var.a && this.b == nl7Var.b && this.c == nl7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = tye.b(this.b);
        return tye.b(this.c) + ((b + ((tye.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(ow6 ow6Var) {
    }
}
