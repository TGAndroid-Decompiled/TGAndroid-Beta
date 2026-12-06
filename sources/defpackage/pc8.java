package defpackage;
public final class pc8 implements Runnable {
    public final byte a;
    public final yc8 b;

    public pc8(yc8 yc8Var, byte b) {
        this.a = b;
        this.b = yc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yc8 yc8Var = this.b;
        switch (b) {
            case 0:
                dd8 dd8Var = yc8Var.x;
                zc8 zc8Var = dd8Var.q1;
                if (zc8Var != null) {
                    dkb dkbVar = ((ujb) zc8Var).d;
                    dkbVar.Z0 = false;
                    dkbVar.U();
                }
                dd8Var.W0(false);
                dd8Var.H2 = true;
                dd8Var.k0.E(true);
                return;
            case 1:
                dd8 dd8Var2 = yc8Var.x;
                dd8Var2.t3 = true;
                dd8Var2.setActive(false);
                return;
            case 2:
                dd8 dd8Var3 = yc8Var.x;
                dd8Var3.t3 = true;
                dd8Var3.setActive(false);
                return;
            default:
                ((ujb) yc8Var.x.q1).g(false);
                return;
        }
    }
}
