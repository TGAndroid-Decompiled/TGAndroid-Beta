package defpackage;
public final class ih5 implements Runnable {
    public final byte a;
    public final jh5 b;

    public ih5(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                int width = jh5Var.getWidth();
                int height = jh5Var.getHeight();
                if (jh5Var.w && !jh5Var.y && width > 0 && height > 0 && !jh5Var.a.isEmpty() && jh5Var.F > 0.0f && jh5Var.b() && Math.abs(Math.log((width / height) / jh5Var.F)) > 0.06d) {
                    jh5Var.f(true);
                    return;
                }
                return;
            default:
                if (jh5Var.y) {
                    jh5Var.g();
                    jh5Var.post(new ih5(jh5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
