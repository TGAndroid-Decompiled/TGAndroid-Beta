package defpackage;
public final class mz7 implements Runnable {
    public final byte a;
    public final h08 b;
    public final gt9 c;

    public mz7(h08 h08Var, gt9 gt9Var, byte b) {
        this.a = b;
        this.b = h08Var;
        this.c = gt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gt9 gt9Var = this.c;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                h08Var.C0(gt9Var, true);
                return;
            default:
                h08Var.B0(gt9Var);
                return;
        }
    }
}
