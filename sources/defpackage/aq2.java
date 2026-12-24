package defpackage;
public final class aq2 implements Runnable {
    public final byte a;
    public final gq2 b;
    public final long c;

    public aq2(gq2 gq2Var, long j, byte b) {
        this.a = b;
        this.b = gq2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gq2 gq2Var = this.b;
        switch (b) {
            case 0:
                gq2Var.a0(j);
                return;
            default:
                gq2Var.presentFragment(zv1.fa(j));
                return;
        }
    }
}
