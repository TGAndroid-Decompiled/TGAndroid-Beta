package defpackage;
public final class sj9 implements Runnable {
    public final byte a;
    public final xk9 b;
    public final w99 c;

    public sj9(xk9 xk9Var, w99 w99Var, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = w99Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w99 w99Var = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                xk9Var.setItemAnimator(w99Var);
                return;
            case 1:
                xk9Var.setItemAnimator(w99Var);
                return;
            default:
                xk9Var.setItemAnimator(w99Var);
                return;
        }
    }
}
