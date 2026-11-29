package defpackage;
public final class sc5 implements Runnable {
    public final byte a;
    public final tc5 b;

    public sc5(tc5 tc5Var, byte b) {
        this.a = b;
        this.b = tc5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tc5 tc5Var = this.b;
        switch (b) {
            case 0:
                int width = tc5Var.getWidth();
                int height = tc5Var.getHeight();
                if (tc5Var.w && !tc5Var.y && width > 0 && height > 0 && !tc5Var.a.isEmpty() && tc5Var.F > 0.0f && tc5Var.b() && Math.abs(Math.log((width / height) / tc5Var.F)) > 0.06d) {
                    tc5Var.f(true);
                    return;
                }
                return;
            default:
                if (tc5Var.y) {
                    tc5Var.g();
                    tc5Var.post(new sc5(tc5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
