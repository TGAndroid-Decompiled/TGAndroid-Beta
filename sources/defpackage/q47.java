package defpackage;
public final class q47 implements Runnable {
    public final byte a;
    public final v47 b;
    public final jp8 c;

    public q47(v47 v47Var, jp8 jp8Var, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = jp8Var;
    }

    @Override
    public final void run() {
        j2c j2cVar;
        byte b = this.a;
        jp8 jp8Var = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.p.S(v47Var.f0(jp8Var));
                j80 j80Var = v47Var.l;
                if (jp8Var.q().a(17)) {
                    j2cVar = jp8Var.y0();
                } else {
                    j2cVar = j2c.a;
                }
                j80Var.w(j2cVar);
                return;
            default:
                v47Var.p.S(v47Var.f0(jp8Var));
                return;
        }
    }
}
