package defpackage;
public final class kb1 implements Runnable {
    public final byte a;
    public final gc1 b;

    public kb1(gc1 gc1Var, byte b) {
        this.a = b;
        this.b = gc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gc1 gc1Var = this.b;
        switch (b) {
            case 0:
                gc1Var.t0(false);
                return;
            default:
                gc1Var.k0();
                return;
        }
    }
}
