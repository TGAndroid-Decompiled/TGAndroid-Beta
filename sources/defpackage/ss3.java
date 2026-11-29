package defpackage;
public final class ss3 implements Runnable {
    public final byte a;
    public final us3 b;
    public final vs3 c;

    public ss3(us3 us3Var, vs3 vs3Var, byte b) {
        this.a = b;
        this.b = us3Var;
        this.c = vs3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vs3 vs3Var = this.c;
        us3 us3Var = this.b;
        switch (b) {
            case 0:
                vs3Var.I(us3Var.a, us3Var.b);
                return;
            default:
                vs3Var.y(us3Var.a, us3Var.b);
                return;
        }
    }
}
