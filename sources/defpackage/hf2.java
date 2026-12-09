package defpackage;
public final class hf2 implements Runnable {
    public final byte a;
    public final pf2 b;
    public final long c;

    public hf2(pf2 pf2Var, long j, byte b) {
        this.a = b;
        this.b = pf2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        pf2 pf2Var = this.b;
        switch (b) {
            case 0:
                pf2Var.n = j;
                pf2Var.r = true;
                pf2Var.d0();
                return;
            default:
                pf2Var.i0(j);
                return;
        }
    }
}
