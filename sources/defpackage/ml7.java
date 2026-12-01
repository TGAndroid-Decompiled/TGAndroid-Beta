package defpackage;
public final class ml7 implements dj7 {
    public final long a;
    public final long b;
    public final long c;

    public ml7(long j, long j2, long j3) {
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
        if (!(obj instanceof ml7)) {
            return false;
        }
        ml7 ml7Var = (ml7) obj;
        if (this.a == ml7Var.a && this.b == ml7Var.b && this.c == ml7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = pye.b(this.b);
        return pye.b(this.c) + ((b + ((pye.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(ow6 ow6Var) {
    }
}
