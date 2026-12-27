package defpackage;
public final class mh2 implements Runnable {
    public final byte a;
    public final uh2 b;
    public final long c;

    public mh2(uh2 uh2Var, long j, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                uh2Var.n = j;
                uh2Var.r = true;
                uh2Var.l0();
                return;
            default:
                uh2Var.q0(j);
                return;
        }
    }
}
