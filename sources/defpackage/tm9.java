package defpackage;
public final class tm9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final xc9 c;

    public tm9(xn9 xn9Var, xc9 xc9Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = xc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xc9 xc9Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.setItemAnimator(xc9Var);
                return;
            case 1:
                xn9Var.setItemAnimator(xc9Var);
                return;
            default:
                xn9Var.setItemAnimator(xc9Var);
                return;
        }
    }
}
