package defpackage;
public final class hm1 implements Runnable {
    public final byte a;
    public final lm1 b;

    public hm1(lm1 lm1Var, byte b) {
        this.a = b;
        this.b = lm1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lm1 lm1Var = this.b;
        switch (b) {
            case 0:
                im1 im1Var = lm1Var.l0;
                if (im1Var != null) {
                    im1Var.L(lm1Var);
                    return;
                }
                return;
            default:
                lm1Var.requestLayout();
                return;
        }
    }
}
