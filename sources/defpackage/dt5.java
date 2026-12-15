package defpackage;
public final class dt5 implements Runnable {
    public final byte a;
    public final et5 b;

    public dt5(et5 et5Var, byte b) {
        this.a = b;
        this.b = et5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        et5 et5Var = this.b;
        switch (b) {
            case 0:
                et5Var.e.Q(true);
                return;
            default:
                et5Var.e.Q(true);
                return;
        }
    }
}
