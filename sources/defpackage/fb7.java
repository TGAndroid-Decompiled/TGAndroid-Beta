package defpackage;
public final class fb7 implements Runnable {
    public final byte a;
    public final lb7 b;
    public final pw8 c;

    public fb7(lb7 lb7Var, pw8 pw8Var, byte b) {
        this.a = b;
        this.b = lb7Var;
        this.c = pw8Var;
    }

    @Override
    public final void run() {
        lbc lbcVar;
        byte b = this.a;
        pw8 pw8Var = this.c;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                lb7Var.p.P(lb7Var.f0(pw8Var));
                u90 u90Var = lb7Var.l;
                if (pw8Var.q().a(17)) {
                    lbcVar = pw8Var.y0();
                } else {
                    lbcVar = lbc.a;
                }
                u90Var.w(lbcVar);
                return;
            default:
                lb7Var.p.P(lb7Var.f0(pw8Var));
                return;
        }
    }
}
