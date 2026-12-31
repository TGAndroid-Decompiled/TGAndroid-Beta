package defpackage;
public final class h50 implements Runnable {
    public final byte a;
    public final e17 b;
    public final fa3 c;

    public h50(e17 e17Var, fa3 fa3Var, byte b) {
        this.a = b;
        this.b = e17Var;
        this.c = fa3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                e17 e17Var = this.b;
                fa3 fa3Var = this.c;
                synchronized (fa3Var) {
                }
                String str = pjf.a;
                ua3 ua3Var = ((y74) ((l50) e17Var.c)).a.s;
                cl R = ua3Var.R((k37) ua3Var.d.e);
                ua3Var.V(R, 1013, new qa3(R, fa3Var, (byte) 19));
                return;
            default:
                e17 e17Var2 = this.b;
                fa3 fa3Var2 = this.c;
                String str2 = pjf.a;
                ua3 ua3Var2 = ((y74) ((l50) e17Var2.c)).a.s;
                cl U = ua3Var2.U();
                ua3Var2.V(U, 1007, new qa3(U, fa3Var2, (byte) 14));
                return;
        }
    }
}
