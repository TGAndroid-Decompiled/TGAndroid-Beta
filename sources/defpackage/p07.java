package defpackage;
public final class p07 implements Runnable {
    public final byte a;
    public final v07 b;
    public final yj8 c;

    public p07(v07 v07Var, yj8 yj8Var, byte b) {
        this.a = b;
        this.b = v07Var;
        this.c = yj8Var;
    }

    @Override
    public final void run() {
        xvb xvbVar;
        byte b = this.a;
        yj8 yj8Var = this.c;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                v07Var.p.N(v07Var.f0(yj8Var));
                a70 a70Var = v07Var.l;
                if (yj8Var.q().a(17)) {
                    xvbVar = yj8Var.y0();
                } else {
                    xvbVar = xvb.a;
                }
                a70Var.w(xvbVar);
                return;
            default:
                v07Var.p.N(v07Var.f0(yj8Var));
                return;
        }
    }
}
