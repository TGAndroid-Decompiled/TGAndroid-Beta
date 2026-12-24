package defpackage;
public final class ln5 implements Runnable {
    public final byte a;
    public final mn5 b;

    public ln5(mn5 mn5Var, byte b) {
        this.a = b;
        this.b = mn5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mn5 mn5Var = this.b;
        switch (b) {
            case 0:
                int width = mn5Var.getWidth();
                int height = mn5Var.getHeight();
                if (mn5Var.w && !mn5Var.y && width > 0 && height > 0 && !mn5Var.a.isEmpty() && mn5Var.I > 0.0f && mn5Var.b() && Math.abs(Math.log((width / height) / mn5Var.I)) > 0.06d) {
                    mn5Var.f(true);
                    return;
                }
                return;
            default:
                if (mn5Var.y) {
                    mn5Var.g();
                    mn5Var.post(new ln5(mn5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
