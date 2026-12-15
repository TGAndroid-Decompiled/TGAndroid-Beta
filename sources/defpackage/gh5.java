package defpackage;
public final class gh5 implements Runnable {
    public final byte a;
    public final hh5 b;

    public gh5(hh5 hh5Var, byte b) {
        this.a = b;
        this.b = hh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hh5 hh5Var = this.b;
        switch (b) {
            case 0:
                int width = hh5Var.getWidth();
                int height = hh5Var.getHeight();
                if (hh5Var.w && !hh5Var.y && width > 0 && height > 0 && !hh5Var.a.isEmpty() && hh5Var.F > 0.0f && hh5Var.b() && Math.abs(Math.log((width / height) / hh5Var.F)) > 0.06d) {
                    hh5Var.f(true);
                    return;
                }
                return;
            default:
                if (hh5Var.y) {
                    hh5Var.g();
                    hh5Var.post(new gh5(hh5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
