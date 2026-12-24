package defpackage;
public final class ew7 implements Runnable {
    public final byte a;
    public final kw7 b;

    public ew7(kw7 kw7Var, byte b) {
        this.a = b;
        this.b = kw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kw7 kw7Var = this.b;
        switch (b) {
            case 0:
                kw7Var.dismiss();
                return;
            case 1:
                kw7Var.X0(true, false);
                return;
            default:
                kw7Var.X0(true, false);
                return;
        }
    }
}
