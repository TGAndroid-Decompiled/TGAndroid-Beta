package defpackage;
public final class ls8 extends xta {
    public final byte a;
    public final long b;
    public final long c;

    public ls8(long j, long j2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = j;
                this.c = j2;
                return;
            default:
                this.b = j2;
                this.c = j;
                return;
        }
    }

    public static long d(long j, j28 j28Var) {
        long A = j28Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | j28Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return rw6.q(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return rw6.q(sb2, this.c, " }");
        }
    }
}
