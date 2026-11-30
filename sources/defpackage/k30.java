package defpackage;
public final class k30 implements Runnable {
    public final byte a;
    public final uh2 b;
    public final ba3 c;

    public k30(uh2 uh2Var, ba3 ba3Var, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = ba3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                uh2 uh2Var = this.b;
                ba3 ba3Var = this.c;
                synchronized (ba3Var) {
                }
                String str = egc.a;
                qa3 qa3Var = ((y64) ((o30) uh2Var.c)).a.s;
                uj R = qa3Var.R((a27) qa3Var.d.e);
                qa3Var.V(R, 1013, new ma3(R, ba3Var, (byte) 15));
                return;
            default:
                uh2 uh2Var2 = this.b;
                ba3 ba3Var2 = this.c;
                String str2 = egc.a;
                qa3 qa3Var2 = ((y64) ((o30) uh2Var2.c)).a.s;
                uj U = qa3Var2.U();
                qa3Var2.V(U, 1007, new ma3(U, ba3Var2, (byte) 10));
                return;
        }
    }
}
