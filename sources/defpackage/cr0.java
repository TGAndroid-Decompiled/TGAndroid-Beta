package defpackage;
public final class cr0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public cr0(long j, long j2, long j3, ga2 ga2Var) {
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
                er0 er0Var = (er0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                er0Var.c(j2, j3, j, true);
                n7f.c(er0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                d81.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                d81.m0 = valueOf;
                ((ga2) obj).a(d81.l0, valueOf);
                return;
        }
    }

    public cr0(er0 er0Var, long j, long j2, long j3) {
        this.e = er0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
