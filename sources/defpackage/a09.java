package defpackage;
public final class a09 implements Runnable {
    public final byte a;
    public final d09 b;

    public a09(d09 d09Var, byte b) {
        this.a = b;
        this.b = d09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d09 d09Var = this.b;
        switch (b) {
            case 0:
                d09Var.invalidate();
                return;
            default:
                ei9 ei9Var = d09Var.L;
                ei9Var.getAnimatedDrawable().J(0, true, false);
                ei9Var.d();
                return;
        }
    }
}
