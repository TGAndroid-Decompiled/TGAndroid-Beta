package defpackage;
public final class jl8 implements Runnable {
    public final byte a;
    public final sl8 b;

    public jl8(sl8 sl8Var, byte b) {
        this.a = b;
        this.b = sl8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sl8 sl8Var = this.b;
        switch (b) {
            case 0:
                xl8 xl8Var = sl8Var.x;
                tl8 tl8Var = xl8Var.u1;
                if (tl8Var != null) {
                    kub kubVar = ((bub) tl8Var).d;
                    kubVar.c1 = false;
                    kubVar.U();
                }
                xl8Var.W0(false);
                xl8Var.L2 = true;
                xl8Var.o0.E(true);
                return;
            case 1:
                xl8 xl8Var2 = sl8Var.x;
                xl8Var2.x3 = true;
                xl8Var2.setActive(false);
                return;
            case 2:
                xl8 xl8Var3 = sl8Var.x;
                xl8Var3.x3 = true;
                xl8Var3.setActive(false);
                return;
            default:
                ((bub) sl8Var.x.u1).g(false);
                return;
        }
    }
}
