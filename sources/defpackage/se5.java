package defpackage;
public final class se5 implements Runnable {
    public final byte a;
    public final te5 b;

    public se5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                int width = te5Var.getWidth();
                int height = te5Var.getHeight();
                if (te5Var.w && !te5Var.y && width > 0 && height > 0 && !te5Var.a.isEmpty() && te5Var.F > 0.0f && te5Var.b() && Math.abs(Math.log((width / height) / te5Var.F)) > 0.06d) {
                    te5Var.f(true);
                    return;
                }
                return;
            default:
                if (te5Var.y) {
                    te5Var.g();
                    te5Var.post(new se5(te5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
