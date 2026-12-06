package defpackage;
public final class hf5 implements Runnable {
    public final byte a;
    public final if5 b;

    public hf5(if5 if5Var, byte b) {
        this.a = b;
        this.b = if5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        if5 if5Var = this.b;
        switch (b) {
            case 0:
                int width = if5Var.getWidth();
                int height = if5Var.getHeight();
                if (if5Var.w && !if5Var.y && width > 0 && height > 0 && !if5Var.a.isEmpty() && if5Var.F > 0.0f && if5Var.b() && Math.abs(Math.log((width / height) / if5Var.F)) > 0.06d) {
                    if5Var.f(true);
                    return;
                }
                return;
            default:
                if (if5Var.y) {
                    if5Var.g();
                    if5Var.post(new hf5(if5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
