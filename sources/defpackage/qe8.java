package defpackage;
public final class qe8 implements Runnable {
    public final byte a;
    public final ze8 b;

    public qe8(ze8 ze8Var, byte b) {
        this.a = b;
        this.b = ze8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze8 ze8Var = this.b;
        switch (b) {
            case 0:
                ef8 ef8Var = ze8Var.x;
                af8 af8Var = ef8Var.r1;
                if (af8Var != null) {
                    nmb nmbVar = ((emb) af8Var).d;
                    nmbVar.Z0 = false;
                    nmbVar.U();
                }
                ef8Var.W0(false);
                ef8Var.I2 = true;
                ef8Var.l0.E(true);
                return;
            case 1:
                ef8 ef8Var2 = ze8Var.x;
                ef8Var2.u3 = true;
                ef8Var2.setActive(false);
                return;
            case 2:
                ef8 ef8Var3 = ze8Var.x;
                ef8Var3.u3 = true;
                ef8Var3.setActive(false);
                return;
            default:
                ((emb) ze8Var.x.r1).g(false);
                return;
        }
    }
}
