package defpackage;
public final class l08 implements Runnable {
    public final byte a;
    public final xk2 b;

    public l08(xk2 xk2Var, byte b) {
        this.a = b;
        this.b = xk2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk2 xk2Var = this.b;
        switch (b) {
            case 0:
                xk2Var.D(1.0f);
                return;
            default:
                xk2Var.D(1.0f);
                return;
        }
    }
}
