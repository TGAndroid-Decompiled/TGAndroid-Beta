package defpackage;
public final class n19 implements Runnable {
    public final byte a;
    public final q19 b;

    public n19(q19 q19Var, byte b) {
        this.a = b;
        this.b = q19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q19 q19Var = this.b;
        switch (b) {
            case 0:
                q19Var.invalidate();
                return;
            default:
                yj9 yj9Var = q19Var.L;
                yj9Var.getAnimatedDrawable().J(0, true, false);
                yj9Var.d();
                return;
        }
    }
}
