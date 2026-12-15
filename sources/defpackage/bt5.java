package defpackage;
public final class bt5 implements Runnable {
    public final byte a;
    public final ct5 b;

    public bt5(ct5 ct5Var, byte b) {
        this.a = b;
        this.b = ct5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ct5 ct5Var = this.b;
        switch (b) {
            case 0:
                ct5Var.e.Q(true);
                return;
            default:
                ct5Var.e.Q(true);
                return;
        }
    }
}
