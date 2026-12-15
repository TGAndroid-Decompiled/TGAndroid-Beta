package defpackage;
public final class qo7 implements lm7 {
    public final long a;
    public final long b;
    public final long c;

    public qo7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final is4 a() {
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
        if (!(obj instanceof qo7)) {
            return false;
        }
        qo7 qo7Var = (qo7) obj;
        if (this.a == qo7Var.a && this.b == qo7Var.b && this.c == qo7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = h4f.b(this.b);
        return h4f.b(this.c) + ((b + ((h4f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(tz6 tz6Var) {
    }
}
