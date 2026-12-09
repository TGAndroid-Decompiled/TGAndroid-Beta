package defpackage;
public final class ho7 implements Runnable {
    public final byte a;
    public final po7 b;

    public ho7(po7 po7Var, byte b) {
        this.a = b;
        this.b = po7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        po7 po7Var = this.b;
        switch (b) {
            case 0:
                po7Var.dismiss();
                return;
            case 1:
                po7Var.W0(true, false);
                return;
            default:
                po7Var.W0(true, false);
                return;
        }
    }
}
