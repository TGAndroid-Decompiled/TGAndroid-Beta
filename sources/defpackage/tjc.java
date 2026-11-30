package defpackage;
public final class tjc implements Runnable {
    public final byte a;
    public final gbb b;
    public final ba3 c;

    public tjc(gbb gbbVar, ba3 ba3Var, byte b) {
        this.a = b;
        this.b = gbbVar;
        this.c = ba3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gbb gbbVar = this.b;
                ba3 ba3Var = this.c;
                String str = egc.a;
                qa3 qa3Var = ((y64) ((ujc) gbbVar.c)).a.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1015, new ma3(U, ba3Var, (byte) 24));
                return;
            default:
                gbb gbbVar2 = this.b;
                ba3 ba3Var2 = this.c;
                synchronized (ba3Var2) {
                }
                String str2 = egc.a;
                d74 d74Var = ((y64) ((ujc) gbbVar2.c)).a;
                qa3 qa3Var2 = d74Var.s;
                uj R = qa3Var2.R((a27) qa3Var2.d.e);
                qa3Var2.V(R, 1020, new hu2(R, ba3Var2, (byte) 16));
                d74Var.S = null;
                return;
        }
    }
}
