package defpackage;
public final class dm7 implements yj7 {
    public final long a;
    public final long b;
    public final long c;

    public dm7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final er4 a() {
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
        if (!(obj instanceof dm7)) {
            return false;
        }
        dm7 dm7Var = (dm7) obj;
        if (this.a == dm7Var.a && this.b == dm7Var.b && this.c == dm7Var.c) {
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
    public final void b(jx6 jx6Var) {
    }
}
