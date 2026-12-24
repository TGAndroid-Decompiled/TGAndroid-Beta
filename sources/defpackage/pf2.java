package defpackage;
public final class pf2 implements Runnable {
    public final byte a;
    public final xf2 b;
    public final long c;

    public pf2(xf2 xf2Var, long j, byte b) {
        this.a = b;
        this.b = xf2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xf2 xf2Var = this.b;
        switch (b) {
            case 0:
                xf2Var.n = j;
                xf2Var.r = true;
                xf2Var.d0();
                return;
            default:
                xf2Var.i0(j);
                return;
        }
    }
}
