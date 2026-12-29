package defpackage;
public final class kd6 implements Runnable {
    public final byte a;
    public final ld6 b;
    public final pd6 c;

    public kd6(ld6 ld6Var, pd6 pd6Var, byte b) {
        this.a = b;
        this.b = ld6Var;
        this.c = pd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd6 pd6Var = this.c;
        ld6 ld6Var = this.b;
        switch (b) {
            case 0:
                ld6Var.l(pd6Var, false);
                return;
            default:
                ld6Var.l(pd6Var, false);
                return;
        }
    }
}
