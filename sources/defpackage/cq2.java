package defpackage;
public final class cq2 implements Runnable {
    public final byte a;
    public final iq2 b;
    public final long c;

    public cq2(iq2 iq2Var, long j, byte b) {
        this.a = b;
        this.b = iq2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                iq2Var.b0(j);
                return;
            default:
                iq2Var.presentFragment(gw1.da(j));
                return;
        }
    }
}
