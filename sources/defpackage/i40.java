package defpackage;
public final class i40 implements Runnable {
    public final byte a;
    public final bj2 b;
    public final pb3 c;

    public i40(bj2 bj2Var, pb3 pb3Var, byte b) {
        this.a = b;
        this.b = bj2Var;
        this.c = pb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bj2 bj2Var = this.b;
                pb3 pb3Var = this.c;
                synchronized (pb3Var) {
                }
                String str = hic.a;
                ec3 ec3Var = ((p84) ((m40) bj2Var.c)).a.s;
                ck R = ec3Var.R((t37) ec3Var.d.e);
                ec3Var.V(R, 1013, new ac3(R, pb3Var, (byte) 15));
                return;
            default:
                bj2 bj2Var2 = this.b;
                pb3 pb3Var2 = this.c;
                String str2 = hic.a;
                ec3 ec3Var2 = ((p84) ((m40) bj2Var2.c)).a.s;
                ck U = ec3Var2.U();
                ec3Var2.V(U, 1007, new ac3(U, pb3Var2, (byte) 10));
                return;
        }
    }
}
