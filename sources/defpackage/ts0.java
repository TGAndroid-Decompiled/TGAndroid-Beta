package defpackage;
public final class ts0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public ts0(long j, long j2, long j3, hc2 hc2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = hc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                vs0 vs0Var = (vs0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                vs0Var.c(j2, j3, j, true);
                y6h.c(vs0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                x91.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                x91.p0 = valueOf;
                ((hc2) obj).a(x91.o0, valueOf);
                return;
        }
    }

    public ts0(vs0 vs0Var, long j, long j2, long j3) {
        this.e = vs0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
