package defpackage;
public final class rp2 implements Runnable {
    public final byte a;
    public final xp2 b;
    public final long c;

    public rp2(xp2 xp2Var, long j, byte b) {
        this.a = b;
        this.b = xp2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xp2 xp2Var = this.b;
        switch (b) {
            case 0:
                xp2Var.a0(j);
                return;
            default:
                xp2Var.presentFragment(kw1.ga(j));
                return;
        }
    }
}
