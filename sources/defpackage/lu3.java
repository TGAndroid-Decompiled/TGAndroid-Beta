package defpackage;
public final class lu3 implements Runnable {
    public final byte a;
    public final nu3 b;
    public final ou3 c;

    public lu3(nu3 nu3Var, ou3 ou3Var, byte b) {
        this.a = b;
        this.b = nu3Var;
        this.c = ou3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ou3 ou3Var = this.c;
        nu3 nu3Var = this.b;
        switch (b) {
            case 0:
                ou3Var.I(nu3Var.a, nu3Var.b);
                return;
            default:
                ou3Var.y(nu3Var.a, nu3Var.b);
                return;
        }
    }
}
