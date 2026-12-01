package defpackage;
public final class kq0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public kq0(long j, long j2, long j3, o92 o92Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = o92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                mq0 mq0Var = (mq0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                mq0Var.c(j2, j3, j, true);
                r4f.c(mq0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                l71.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                l71.m0 = valueOf;
                ((o92) obj).a(l71.l0, valueOf);
                return;
        }
    }

    public kq0(mq0 mq0Var, long j, long j2, long j3) {
        this.e = mq0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
