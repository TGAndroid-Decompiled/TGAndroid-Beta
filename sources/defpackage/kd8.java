package defpackage;
public final class kd8 implements Runnable {
    public final byte a;
    public final ud8 b;

    public kd8(ud8 ud8Var, byte b) {
        this.a = b;
        this.b = ud8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ud8 ud8Var = this.b;
        switch (b) {
            case 0:
                zd8 zd8Var = ud8Var.x;
                vd8 vd8Var = zd8Var.q1;
                if (vd8Var != null) {
                    ukb ukbVar = ((lkb) vd8Var).d;
                    ukbVar.Z0 = false;
                    ukbVar.U();
                }
                zd8Var.W0(false);
                zd8Var.H2 = true;
                zd8Var.k0.E(true);
                return;
            case 1:
                zd8 zd8Var2 = ud8Var.x;
                zd8Var2.t3 = true;
                zd8Var2.setActive(false);
                return;
            case 2:
                zd8 zd8Var3 = ud8Var.x;
                zd8Var3.t3 = true;
                zd8Var3.setActive(false);
                return;
            default:
                ((lkb) ud8Var.x.q1).g(false);
                return;
        }
    }
}
