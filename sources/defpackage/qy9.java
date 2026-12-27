package defpackage;
public final class qy9 implements Runnable {
    public final byte a;
    public final uz9 b;
    public final yo9 c;

    public qy9(uz9 uz9Var, yo9 yo9Var, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = yo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yo9 yo9Var = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                uz9Var.setItemAnimator(yo9Var);
                return;
            case 1:
                uz9Var.setItemAnimator(yo9Var);
                return;
            default:
                uz9Var.setItemAnimator(yo9Var);
                return;
        }
    }
}
