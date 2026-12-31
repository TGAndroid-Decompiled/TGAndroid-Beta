package defpackage;
public final class nl7 implements gj7 {
    public final long a;
    public final long b;
    public final long c;

    public nl7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    @Override
    public final qq4 a() {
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
        int h = of4.h(this.b);
        return of4.h(this.c) + ((h + ((of4.h(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public nl7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final void b(cx6 cx6Var) {
    }
}
