package defpackage;
public final class op2 implements Runnable {
    public final byte a;
    public final up2 b;
    public final long c;

    public op2(up2 up2Var, long j, byte b) {
        this.a = b;
        this.b = up2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                up2Var.i0(j);
                return;
            default:
                up2Var.presentFragment(yv1.ra(j));
                return;
        }
    }
}
