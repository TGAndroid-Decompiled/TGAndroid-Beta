package defpackage;
public final class cn5 implements Runnable {
    public final byte a;
    public final dn5 b;

    public cn5(dn5 dn5Var, byte b) {
        this.a = b;
        this.b = dn5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dn5 dn5Var = this.b;
        switch (b) {
            case 0:
                int width = dn5Var.getWidth();
                int height = dn5Var.getHeight();
                if (dn5Var.w && !dn5Var.y && width > 0 && height > 0 && !dn5Var.a.isEmpty() && dn5Var.I > 0.0f && dn5Var.b() && Math.abs(Math.log((width / height) / dn5Var.I)) > 0.06d) {
                    dn5Var.f(true);
                    return;
                }
                return;
            default:
                if (dn5Var.y) {
                    dn5Var.g();
                    dn5Var.post(new cn5(dn5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
