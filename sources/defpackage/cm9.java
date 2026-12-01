package defpackage;
public final class cm9 implements Runnable {
    public final byte a;
    public final hn9 b;
    public final gc9 c;

    public cm9(hn9 hn9Var, gc9 gc9Var, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = gc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gc9 gc9Var = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                hn9Var.setItemAnimator(gc9Var);
                return;
            case 1:
                hn9Var.setItemAnimator(gc9Var);
                return;
            default:
                hn9Var.setItemAnimator(gc9Var);
                return;
        }
    }
}
