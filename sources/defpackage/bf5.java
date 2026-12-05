package defpackage;
public final class bf5 implements Runnable {
    public final byte a;
    public final cf5 b;

    public bf5(cf5 cf5Var, byte b) {
        this.a = b;
        this.b = cf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cf5 cf5Var = this.b;
        switch (b) {
            case 0:
                int width = cf5Var.getWidth();
                int height = cf5Var.getHeight();
                if (cf5Var.w && !cf5Var.y && width > 0 && height > 0 && !cf5Var.a.isEmpty() && cf5Var.F > 0.0f && cf5Var.b() && Math.abs(Math.log((width / height) / cf5Var.F)) > 0.06d) {
                    cf5Var.f(true);
                    return;
                }
                return;
            default:
                if (cf5Var.y) {
                    cf5Var.g();
                    cf5Var.post(new bf5(cf5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
