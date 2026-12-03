package defpackage;
public final class sm9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final wc9 c;

    public sm9(xn9 xn9Var, wc9 wc9Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = wc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wc9 wc9Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.setItemAnimator(wc9Var);
                return;
            case 1:
                xn9Var.setItemAnimator(wc9Var);
                return;
            default:
                xn9Var.setItemAnimator(wc9Var);
                return;
        }
    }
}
