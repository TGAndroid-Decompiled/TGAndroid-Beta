package defpackage;
public final class te5 implements Runnable {
    public final byte a;
    public final ue5 b;

    public te5(ue5 ue5Var, byte b) {
        this.a = b;
        this.b = ue5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ue5 ue5Var = this.b;
        switch (b) {
            case 0:
                int width = ue5Var.getWidth();
                int height = ue5Var.getHeight();
                if (ue5Var.w && !ue5Var.y && width > 0 && height > 0 && !ue5Var.a.isEmpty() && ue5Var.F > 0.0f && ue5Var.b() && Math.abs(Math.log((width / height) / ue5Var.F)) > 0.06d) {
                    ue5Var.f(true);
                    return;
                }
                return;
            default:
                if (ue5Var.y) {
                    ue5Var.g();
                    ue5Var.post(new te5(ue5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
