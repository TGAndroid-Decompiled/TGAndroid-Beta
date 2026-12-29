package defpackage;
public final class vr0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public vr0(long j, long j2, long j3, ga2 ga2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ga2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                xr0 xr0Var = (xr0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                xr0Var.c(j2, j3, j, true);
                f1i.c(xr0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                t81.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                t81.p0 = valueOf;
                ((ga2) obj).a(t81.o0, valueOf);
                return;
        }
    }

    public vr0(xr0 xr0Var, long j, long j2, long j3) {
        this.e = xr0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
