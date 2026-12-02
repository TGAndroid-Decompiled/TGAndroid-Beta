package defpackage;
public final class tm9 implements Runnable {
    public final byte a;
    public final yn9 b;
    public final xc9 c;

    public tm9(yn9 yn9Var, xc9 xc9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = xc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xc9 xc9Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.setItemAnimator(xc9Var);
                return;
            case 1:
                yn9Var.setItemAnimator(xc9Var);
                return;
            default:
                yn9Var.setItemAnimator(xc9Var);
                return;
        }
    }
}
