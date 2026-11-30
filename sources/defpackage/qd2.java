package defpackage;
public final class qd2 implements Runnable {
    public final byte a;
    public final yd2 b;
    public final long c;

    public qd2(yd2 yd2Var, long j, byte b) {
        this.a = b;
        this.b = yd2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.n = j;
                yd2Var.r = true;
                yd2Var.b0();
                return;
            default:
                yd2Var.g0(j);
                return;
        }
    }
}
