package defpackage;
public final class rb7 implements Runnable {
    public final byte a;
    public final sb7 b;

    public rb7(sb7 sb7Var, byte b) {
        this.a = b;
        this.b = sb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                if (sb7Var.W != -1) {
                    rv7.f(sb7Var.Y.d0.x).j(sb7Var.W);
                    sb7Var.W = -1;
                    return;
                }
                return;
            case 1:
                sb7Var.Y.i();
                return;
            default:
                if (sb7Var.W != -1) {
                    rv7.f(sb7Var.Y.d0.x).j(sb7Var.W);
                    sb7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
