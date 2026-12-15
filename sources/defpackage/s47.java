package defpackage;
public final class s47 implements Runnable {
    public final byte a;
    public final x47 b;
    public final lp8 c;

    public s47(x47 x47Var, lp8 lp8Var, byte b) {
        this.a = b;
        this.b = x47Var;
        this.c = lp8Var;
    }

    @Override
    public final void run() {
        l2c l2cVar;
        byte b = this.a;
        lp8 lp8Var = this.c;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                x47Var.p.S(x47Var.f0(lp8Var));
                j80 j80Var = x47Var.l;
                if (lp8Var.q().a(17)) {
                    l2cVar = lp8Var.y0();
                } else {
                    l2cVar = l2c.a;
                }
                j80Var.w(l2cVar);
                return;
            default:
                x47Var.p.S(x47Var.f0(lp8Var));
                return;
        }
    }
}
