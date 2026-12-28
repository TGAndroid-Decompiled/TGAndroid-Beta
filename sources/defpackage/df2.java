package defpackage;
public final class df2 implements Runnable {
    public final byte a;
    public final lf2 b;
    public final long c;

    public df2(lf2 lf2Var, long j, byte b) {
        this.a = b;
        this.b = lf2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        lf2 lf2Var = this.b;
        switch (b) {
            case 0:
                lf2Var.n = j;
                lf2Var.r = true;
                lf2Var.l0();
                return;
            default:
                lf2Var.q0(j);
                return;
        }
    }
}
