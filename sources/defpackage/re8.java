package defpackage;
public final class re8 implements Runnable {
    public final byte a;
    public final af8 b;

    public re8(af8 af8Var, byte b) {
        this.a = b;
        this.b = af8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        af8 af8Var = this.b;
        switch (b) {
            case 0:
                ff8 ff8Var = af8Var.x;
                bf8 bf8Var = ff8Var.r1;
                if (bf8Var != null) {
                    qmb qmbVar = ((hmb) bf8Var).d;
                    qmbVar.Z0 = false;
                    qmbVar.U();
                }
                ff8Var.W0(false);
                ff8Var.I2 = true;
                ff8Var.l0.E(true);
                return;
            case 1:
                ff8 ff8Var2 = af8Var.x;
                ff8Var2.u3 = true;
                ff8Var2.setActive(false);
                return;
            case 2:
                ff8 ff8Var3 = af8Var.x;
                ff8Var3.u3 = true;
                ff8Var3.setActive(false);
                return;
            default:
                ((hmb) af8Var.x.r1).g(false);
                return;
        }
    }
}
