package defpackage;
public final class gp3 implements Runnable {
    public final byte a;
    public final lp3 b;
    public final String c;

    public gp3(lp3 lp3Var, String str, byte b) {
        this.a = b;
        this.b = lp3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        lp3 lp3Var = this.b;
        switch (b) {
            case 0:
                lp3Var.D(str);
                return;
            default:
                lp3Var.L = str;
                io3 io3Var = new io3(dcc.A0(dcc.F0(str, null, null, false)), 0L, null, false);
                io3Var.e = str;
                io3Var.f = 2131232502;
                lp3Var.c(io3Var);
                return;
        }
    }
}
