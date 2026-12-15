package defpackage;
public final class ne8 implements Runnable {
    public final byte a;
    public final we8 b;

    public ne8(we8 we8Var, byte b) {
        this.a = b;
        this.b = we8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        we8 we8Var = this.b;
        switch (b) {
            case 0:
                bf8 bf8Var = we8Var.x;
                xe8 xe8Var = bf8Var.r1;
                if (xe8Var != null) {
                    gmb gmbVar = ((xlb) xe8Var).d;
                    gmbVar.Z0 = false;
                    gmbVar.U();
                }
                bf8Var.W0(false);
                bf8Var.I2 = true;
                bf8Var.l0.E(true);
                return;
            case 1:
                bf8 bf8Var2 = we8Var.x;
                bf8Var2.u3 = true;
                bf8Var2.setActive(false);
                return;
            case 2:
                bf8 bf8Var3 = we8Var.x;
                bf8Var3.u3 = true;
                bf8Var3.setActive(false);
                return;
            default:
                ((xlb) we8Var.x.r1).g(false);
                return;
        }
    }
}
