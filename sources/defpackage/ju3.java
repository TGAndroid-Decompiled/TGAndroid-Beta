package defpackage;
public final class ju3 implements Runnable {
    public final byte a;
    public final lu3 b;
    public final mu3 c;

    public ju3(lu3 lu3Var, mu3 mu3Var, byte b) {
        this.a = b;
        this.b = lu3Var;
        this.c = mu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mu3 mu3Var = this.c;
        lu3 lu3Var = this.b;
        switch (b) {
            case 0:
                mu3Var.I(lu3Var.a, lu3Var.b);
                return;
            default:
                mu3Var.y(lu3Var.a, lu3Var.b);
                return;
        }
    }
}
