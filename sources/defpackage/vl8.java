package defpackage;
public final class vl8 implements Runnable {
    public final byte a;
    public final em8 b;

    public vl8(em8 em8Var, byte b) {
        this.a = b;
        this.b = em8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        em8 em8Var = this.b;
        switch (b) {
            case 0:
                jm8 jm8Var = em8Var.x;
                fm8 fm8Var = jm8Var.u1;
                if (fm8Var != null) {
                    nvb nvbVar = ((evb) fm8Var).d;
                    nvbVar.c1 = false;
                    nvbVar.U();
                }
                jm8Var.W0(false);
                jm8Var.L2 = true;
                jm8Var.o0.E(true);
                return;
            case 1:
                jm8 jm8Var2 = em8Var.x;
                jm8Var2.x3 = true;
                jm8Var2.setActive(false);
                return;
            case 2:
                jm8 jm8Var3 = em8Var.x;
                jm8Var3.x3 = true;
                jm8Var3.setActive(false);
                return;
            default:
                ((evb) em8Var.x.u1).g(false);
                return;
        }
    }
}
