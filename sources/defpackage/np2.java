package defpackage;
public final class np2 implements Runnable {
    public final byte a;
    public final tp2 b;
    public final long c;

    public np2(tp2 tp2Var, long j, byte b) {
        this.a = b;
        this.b = tp2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        tp2 tp2Var = this.b;
        switch (b) {
            case 0:
                tp2Var.i0(j);
                return;
            default:
                tp2Var.presentFragment(yv1.ra(j));
                return;
        }
    }
}
