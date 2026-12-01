package defpackage;
public final class ha8 implements Runnable {
    public final byte a;
    public final ra8 b;

    public ha8(ra8 ra8Var, byte b) {
        this.a = b;
        this.b = ra8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ra8 ra8Var = this.b;
        switch (b) {
            case 0:
                xa8 xa8Var = ra8Var.x;
                sa8 sa8Var = xa8Var.G1;
                if (sa8Var != null) {
                    nhb nhbVar = ((ehb) sa8Var).d;
                    nhbVar.Z0 = false;
                    nhbVar.U();
                }
                xa8Var.c1(false);
                xa8Var.X2 = true;
                xa8Var.A0.E(true);
                return;
            case 1:
                xa8 xa8Var2 = ra8Var.x;
                xa8Var2.J3 = true;
                xa8Var2.setActive(false);
                return;
            case 2:
                xa8 xa8Var3 = ra8Var.x;
                xa8Var3.J3 = true;
                xa8Var3.setActive(false);
                return;
            default:
                ((ehb) ra8Var.x.G1).g(false);
                return;
        }
    }
}
