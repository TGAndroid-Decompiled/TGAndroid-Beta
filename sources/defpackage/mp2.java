package defpackage;
public final class mp2 implements Runnable {
    public final byte a;
    public final sp2 b;
    public final long c;

    public mp2(sp2 sp2Var, long j, byte b) {
        this.a = b;
        this.b = sp2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                sp2Var.a0(j);
                return;
            default:
                sp2Var.presentFragment(gw1.ga(j));
                return;
        }
    }
}
