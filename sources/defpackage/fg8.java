package defpackage;
public final class fg8 implements Runnable {
    public final byte a;
    public final og8 b;

    public fg8(og8 og8Var, byte b) {
        this.a = b;
        this.b = og8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        og8 og8Var = this.b;
        switch (b) {
            case 0:
                tg8 tg8Var = og8Var.x;
                pg8 pg8Var = tg8Var.u1;
                if (pg8Var != null) {
                    lmb lmbVar = ((cmb) pg8Var).d;
                    lmbVar.c1 = false;
                    lmbVar.U();
                }
                tg8Var.W0(false);
                tg8Var.L2 = true;
                tg8Var.o0.E(true);
                return;
            case 1:
                tg8 tg8Var2 = og8Var.x;
                tg8Var2.x3 = true;
                tg8Var2.setActive(false);
                return;
            case 2:
                tg8 tg8Var3 = og8Var.x;
                tg8Var3.x3 = true;
                tg8Var3.setActive(false);
                return;
            default:
                ((cmb) og8Var.x.u1).g(false);
                return;
        }
    }
}
