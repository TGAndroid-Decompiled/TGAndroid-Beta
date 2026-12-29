package defpackage;
public final class cr9 implements Runnable {
    public final byte a;
    public final fs9 b;
    public final lh9 c;

    public cr9(fs9 fs9Var, lh9 lh9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = lh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lh9 lh9Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.setItemAnimator(lh9Var);
                return;
            case 1:
                fs9Var.setItemAnimator(lh9Var);
                return;
            default:
                fs9Var.setItemAnimator(lh9Var);
                return;
        }
    }
}
