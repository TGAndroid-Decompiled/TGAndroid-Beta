package defpackage;
public final class so3 implements Runnable {
    public final byte a;
    public final xo3 b;
    public final String c;

    public so3(xo3 xo3Var, String str, byte b) {
        this.a = b;
        this.b = xo3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xo3 xo3Var = this.b;
        switch (b) {
            case 0:
                xo3Var.E(str);
                return;
            default:
                xo3Var.O = str;
                rn3 rn3Var = new rn3(paf.A0(paf.H0(str, null, null)), 0L, null, false);
                rn3Var.e = str;
                rn3Var.f = 2131232507;
                xo3Var.c(rn3Var);
                return;
        }
    }
}
