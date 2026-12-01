package defpackage;
public final class uo2 implements Runnable {
    public final byte a;
    public final ap2 b;
    public final long c;

    public uo2(ap2 ap2Var, long j, byte b) {
        this.a = b;
        this.b = ap2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ap2 ap2Var = this.b;
        switch (b) {
            case 0:
                ap2Var.a0(j);
                return;
            default:
                ap2Var.presentFragment(ov1.ga(j));
                return;
        }
    }
}
