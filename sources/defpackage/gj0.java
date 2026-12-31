package defpackage;
public final class gj0 implements Runnable {
    public final byte a;
    public final ij0 b;

    public gj0(ij0 ij0Var, byte b) {
        this.a = b;
        this.b = ij0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ij0 ij0Var = this.b;
        switch (b) {
            case 0:
                ij0Var.a(null, false);
                return;
            default:
                ij0Var.b(true);
                return;
        }
    }
}
