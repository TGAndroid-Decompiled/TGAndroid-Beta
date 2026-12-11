package defpackage;
public final class qp2 implements Runnable {
    public final byte a;
    public final wp2 b;
    public final long c;

    public qp2(wp2 wp2Var, long j, byte b) {
        this.a = b;
        this.b = wp2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        wp2 wp2Var = this.b;
        switch (b) {
            case 0:
                wp2Var.b0(j);
                return;
            default:
                wp2Var.presentFragment(hw1.ha(j));
                return;
        }
    }
}
