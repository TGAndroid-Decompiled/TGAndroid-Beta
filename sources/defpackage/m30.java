package defpackage;
public final class m30 implements Runnable {
    public final byte a;
    public final uh2 b;
    public final sh5 c;

    public m30(uh2 uh2Var, sh5 sh5Var, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = sh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sh5 sh5Var = this.c;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                String str = egc.a;
                qa3 qa3Var = ((y64) ((o30) uh2Var.c)).a.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1032, new pa3(U, sh5Var, (byte) 7));
                return;
            default:
                String str2 = egc.a;
                qa3 qa3Var2 = ((y64) ((o30) uh2Var.c)).a.s;
                uj U2 = qa3Var2.U();
                qa3Var2.V(U2, 1031, new ma3(U2, sh5Var, (byte) 20));
                return;
        }
    }
}
