package defpackage;
public final class ad5 implements Runnable {
    public final byte a;
    public final bd5 b;

    public ad5(bd5 bd5Var, byte b) {
        this.a = b;
        this.b = bd5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bd5 bd5Var = this.b;
        switch (b) {
            case 0:
                int width = bd5Var.getWidth();
                int height = bd5Var.getHeight();
                if (bd5Var.w && !bd5Var.y && width > 0 && height > 0 && !bd5Var.a.isEmpty() && bd5Var.F > 0.0f && bd5Var.b() && Math.abs(Math.log((width / height) / bd5Var.F)) > 0.06d) {
                    bd5Var.f(true);
                    return;
                }
                return;
            default:
                if (bd5Var.y) {
                    bd5Var.g();
                    bd5Var.post(new ad5(bd5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
