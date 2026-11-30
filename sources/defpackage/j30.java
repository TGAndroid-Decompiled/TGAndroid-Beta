package defpackage;
public final class j30 implements Runnable {
    public final byte a;
    public final uh2 b;
    public final Exception c;

    public j30(uh2 uh2Var, Exception exc, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                String str = egc.a;
                qa3 qa3Var = ((y64) ((o30) uh2Var.c)).a.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1029, new ma3(U, exc, (byte) 5));
                return;
            default:
                String str2 = egc.a;
                qa3 qa3Var2 = ((y64) ((o30) uh2Var.c)).a.s;
                uj U2 = qa3Var2.U();
                qa3Var2.V(U2, 1014, new ma3(U2, exc, (byte) 27));
                return;
        }
    }
}
