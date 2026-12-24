package defpackage;
public final class jy8 extends s0b {
    public final byte a;
    public final long b;
    public final long c;

    public jy8(long j, long j2, byte b) {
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

    public static long d(long j, m88 m88Var) {
        long A = m88Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | m88Var.C()) + j) & 8589934591L;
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
                return j47.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return j47.p(sb2, this.c, " }");
        }
    }
}
