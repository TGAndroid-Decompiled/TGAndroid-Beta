package defpackage;
public final class h27 implements Runnable {
    public final byte a;
    public final n27 b;
    public final ul8 c;

    public h27(n27 n27Var, ul8 ul8Var, byte b) {
        this.a = b;
        this.b = n27Var;
        this.c = ul8Var;
    }

    @Override
    public final void run() {
        xxb xxbVar;
        byte b = this.a;
        ul8 ul8Var = this.c;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                n27Var.p.T(n27Var.f0(ul8Var));
                x70 x70Var = n27Var.l;
                if (ul8Var.q().a(17)) {
                    xxbVar = ul8Var.y0();
                } else {
                    xxbVar = xxb.a;
                }
                x70Var.w(xxbVar);
                return;
            default:
                n27Var.p.T(n27Var.f0(ul8Var));
                return;
        }
    }
}
