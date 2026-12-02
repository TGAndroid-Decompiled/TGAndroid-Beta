package defpackage;
public final class lt3 implements Runnable {
    public final byte a;
    public final nt3 b;
    public final ot3 c;

    public lt3(nt3 nt3Var, ot3 ot3Var, byte b) {
        this.a = b;
        this.b = nt3Var;
        this.c = ot3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ot3 ot3Var = this.c;
        nt3 nt3Var = this.b;
        switch (b) {
            case 0:
                ot3Var.I(nt3Var.a, nt3Var.b);
                return;
            default:
                ot3Var.y(nt3Var.a, nt3Var.b);
                return;
        }
    }
}
