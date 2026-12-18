package defpackage;
public final class em5 implements Runnable {
    public final byte a;
    public final fm5 b;

    public em5(fm5 fm5Var, byte b) {
        this.a = b;
        this.b = fm5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fm5 fm5Var = this.b;
        switch (b) {
            case 0:
                int width = fm5Var.getWidth();
                int height = fm5Var.getHeight();
                if (fm5Var.w && !fm5Var.y && width > 0 && height > 0 && !fm5Var.a.isEmpty() && fm5Var.I > 0.0f && fm5Var.b() && Math.abs(Math.log((width / height) / fm5Var.I)) > 0.06d) {
                    fm5Var.f(true);
                    return;
                }
                return;
            default:
                if (fm5Var.y) {
                    fm5Var.g();
                    fm5Var.post(new em5(fm5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
