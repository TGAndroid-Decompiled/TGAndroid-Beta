package defpackage;
public final class cs2 implements Runnable {
    public final byte a;
    public final is2 b;
    public final long c;

    public cs2(is2 is2Var, long j, byte b) {
        this.a = b;
        this.b = is2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        is2 is2Var = this.b;
        switch (b) {
            case 0:
                is2Var.i0(j);
                return;
            default:
                is2Var.presentFragment(rx1.ra(j));
                return;
        }
    }
}
