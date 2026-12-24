package defpackage;
public final class sp7 implements nn7 {
    public final long a;
    public final long b;
    public final long c;

    public sp7(long j, long j2, long j3) {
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
        if (!(obj instanceof sp7)) {
            return false;
        }
        sp7 sp7Var = (sp7) obj;
        if (this.a == sp7Var.a && this.b == sp7Var.b && this.c == sp7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = m7f.b(this.b);
        return m7f.b(this.c) + ((b + ((m7f.b(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    @Override
    public final void b(v07 v07Var) {
    }
}
