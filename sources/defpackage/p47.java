package defpackage;
public final class p47 implements Runnable {
    public final byte a;
    public final u47 b;
    public final ip8 c;

    public p47(u47 u47Var, ip8 ip8Var, byte b) {
        this.a = b;
        this.b = u47Var;
        this.c = ip8Var;
    }

    @Override
    public final void run() {
        h2c h2cVar;
        byte b = this.a;
        ip8 ip8Var = this.c;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                u47Var.p.S(u47Var.f0(ip8Var));
                j80 j80Var = u47Var.l;
                if (ip8Var.q().a(17)) {
                    h2cVar = ip8Var.y0();
                } else {
                    h2cVar = h2c.a;
                }
                j80Var.w(h2cVar);
                return;
            default:
                u47Var.p.S(u47Var.f0(ip8Var));
                return;
        }
    }
}
