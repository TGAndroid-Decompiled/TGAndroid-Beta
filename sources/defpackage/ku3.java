package defpackage;
public final class ku3 implements Runnable {
    public final byte a;
    public final mu3 b;
    public final nu3 c;

    public ku3(mu3 mu3Var, nu3 nu3Var, byte b) {
        this.a = b;
        this.b = mu3Var;
        this.c = nu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nu3 nu3Var = this.c;
        mu3 mu3Var = this.b;
        switch (b) {
            case 0:
                nu3Var.I(mu3Var.a, mu3Var.b);
                return;
            default:
                nu3Var.y(mu3Var.a, mu3Var.b);
                return;
        }
    }
}
