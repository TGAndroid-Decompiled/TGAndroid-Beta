package defpackage;
public final class th2 implements Runnable {
    public final byte a;
    public final bi2 b;
    public final long c;

    public th2(bi2 bi2Var, long j, byte b) {
        this.a = b;
        this.b = bi2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bi2 bi2Var = this.b;
        switch (b) {
            case 0:
                bi2Var.n = j;
                bi2Var.r = true;
                bi2Var.k0();
                return;
            default:
                bi2Var.p0(j);
                return;
        }
    }
}
