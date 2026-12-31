package defpackage;
public final class mof implements Runnable {
    public final byte a;
    public final xc9 b;
    public final fa3 c;

    public mof(xc9 xc9Var, fa3 fa3Var, byte b) {
        this.a = b;
        this.b = xc9Var;
        this.c = fa3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xc9 xc9Var = this.b;
                fa3 fa3Var = this.c;
                String str = pjf.a;
                ua3 ua3Var = ((y74) ((nof) xc9Var.c)).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1015, new qa3(U, fa3Var, (byte) 28));
                return;
            default:
                xc9 xc9Var2 = this.b;
                fa3 fa3Var2 = this.c;
                synchronized (fa3Var2) {
                }
                String str2 = pjf.a;
                e84 e84Var = ((y74) ((nof) xc9Var2.c)).a;
                ua3 ua3Var2 = e84Var.s;
                cl R = ua3Var2.R((k37) ua3Var2.d.e);
                ua3Var2.V(R, 1020, new mm2(R, fa3Var2, (byte) 18));
                e84Var.S = null;
                return;
        }
    }
}
