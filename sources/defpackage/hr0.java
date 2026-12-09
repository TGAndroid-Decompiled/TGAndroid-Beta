package defpackage;
public final class hr0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public hr0(long j, long j2, long j3, ka2 ka2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ka2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                jr0 jr0Var = (jr0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                jr0Var.c(j2, j3, j, true);
                j8f.c(jr0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                i81.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                i81.m0 = valueOf;
                ((ka2) obj).a(i81.l0, valueOf);
                return;
        }
    }

    public hr0(jr0 jr0Var, long j, long j2, long j3) {
        this.e = jr0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
