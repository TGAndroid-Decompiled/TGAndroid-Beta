package defpackage;
public final class fk7 implements wh7 {
    public final long a;
    public final long b;
    public final long c;

    public fk7(long j, long j2, long j3) {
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
        if (!(obj instanceof fk7)) {
            return false;
        }
        fk7 fk7Var = (fk7) obj;
        if (this.a == fk7Var.a && this.b == fk7Var.b && this.c == fk7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = dwe.b(this.b);
        return dwe.b(this.c) + ((b + ((dwe.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(jv6 jv6Var) {
    }
}
