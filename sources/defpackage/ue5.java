package defpackage;
public final class ue5 implements Runnable {
    public final byte a;
    public final ve5 b;

    public ue5(ve5 ve5Var, byte b) {
        this.a = b;
        this.b = ve5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ve5 ve5Var = this.b;
        switch (b) {
            case 0:
                int width = ve5Var.getWidth();
                int height = ve5Var.getHeight();
                if (ve5Var.w && !ve5Var.y && width > 0 && height > 0 && !ve5Var.a.isEmpty() && ve5Var.F > 0.0f && ve5Var.b() && Math.abs(Math.log((width / height) / ve5Var.F)) > 0.06d) {
                    ve5Var.f(true);
                    return;
                }
                return;
            default:
                if (ve5Var.y) {
                    ve5Var.g();
                    ve5Var.post(new ue5(ve5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
