package defpackage;
public final class ru8 implements Runnable {
    public final byte a;
    public final uu8 b;

    public ru8(uu8 uu8Var, byte b) {
        this.a = b;
        this.b = uu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uu8 uu8Var = this.b;
        switch (b) {
            case 0:
                uu8Var.invalidate();
                return;
            default:
                lc9 lc9Var = uu8Var.L;
                lc9Var.getAnimatedDrawable().J(0, true, false);
                lc9Var.d();
                return;
        }
    }
}
