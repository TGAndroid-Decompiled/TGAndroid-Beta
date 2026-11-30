package defpackage;
public final class e98 implements Runnable {
    public final byte a;
    public final o98 b;

    public e98(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                t98 t98Var = o98Var.x;
                p98 p98Var = t98Var.G1;
                if (p98Var != null) {
                    jgb jgbVar = ((agb) p98Var).d;
                    jgbVar.Z0 = false;
                    jgbVar.U();
                }
                t98Var.c1(false);
                t98Var.X2 = true;
                t98Var.A0.E(true);
                return;
            case 1:
                t98 t98Var2 = o98Var.x;
                t98Var2.J3 = true;
                t98Var2.setActive(false);
                return;
            case 2:
                t98 t98Var3 = o98Var.x;
                t98Var3.J3 = true;
                t98Var3.setActive(false);
                return;
            default:
                ((agb) o98Var.x.G1).g(false);
                return;
        }
    }
}
