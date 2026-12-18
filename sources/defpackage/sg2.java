package defpackage;
public final class sg2 implements Runnable {
    public final byte a;
    public final ah2 b;
    public final long c;

    public sg2(ah2 ah2Var, long j, byte b) {
        this.a = b;
        this.b = ah2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ah2 ah2Var = this.b;
        switch (b) {
            case 0:
                ah2Var.n = j;
                ah2Var.r = true;
                ah2Var.k0();
                return;
            default:
                ah2Var.p0(j);
                return;
        }
    }
}
