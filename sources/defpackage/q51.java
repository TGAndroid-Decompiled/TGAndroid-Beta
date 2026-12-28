package defpackage;
public final class q51 implements Runnable {
    public final byte a;
    public final x51 b;

    public q51(x51 x51Var, byte b) {
        this.a = b;
        this.b = x51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x51 x51Var = this.b;
        switch (b) {
            case 0:
                x51Var.r0();
                return;
            case 1:
                x51Var.v0();
                return;
            default:
                q51 q51Var = x51Var.e;
                nm.r(q51Var);
                nm.i3(q51Var, 5000L);
                return;
        }
    }
}
