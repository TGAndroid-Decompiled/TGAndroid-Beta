package defpackage;
public final class ia8 implements Runnable {
    public final byte a;
    public final sa8 b;

    public ia8(sa8 sa8Var, byte b) {
        this.a = b;
        this.b = sa8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sa8 sa8Var = this.b;
        switch (b) {
            case 0:
                ya8 ya8Var = sa8Var.x;
                ta8 ta8Var = ya8Var.G1;
                if (ta8Var != null) {
                    ohb ohbVar = ((fhb) ta8Var).d;
                    ohbVar.Z0 = false;
                    ohbVar.U();
                }
                ya8Var.c1(false);
                ya8Var.X2 = true;
                ya8Var.A0.E(true);
                return;
            case 1:
                ya8 ya8Var2 = sa8Var.x;
                ya8Var2.J3 = true;
                ya8Var2.setActive(false);
                return;
            case 2:
                ya8 ya8Var3 = sa8Var.x;
                ya8Var3.J3 = true;
                ya8Var3.setActive(false);
                return;
            default:
                ((fhb) sa8Var.x.G1).g(false);
                return;
        }
    }
}
