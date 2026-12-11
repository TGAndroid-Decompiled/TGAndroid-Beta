package defpackage;
public final class gf2 implements Runnable {
    public final byte a;
    public final of2 b;
    public final long c;

    public gf2(of2 of2Var, long j, byte b) {
        this.a = b;
        this.b = of2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        of2 of2Var = this.b;
        switch (b) {
            case 0:
                of2Var.n = j;
                of2Var.r = true;
                of2Var.e0();
                return;
            default:
                of2Var.j0(j);
                return;
        }
    }
}
