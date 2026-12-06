package defpackage;
public final class ko9 implements Runnable {
    public final byte a;
    public final op9 b;
    public final ne9 c;

    public ko9(op9 op9Var, ne9 ne9Var, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = ne9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ne9 ne9Var = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                op9Var.setItemAnimator(ne9Var);
                return;
            case 1:
                op9Var.setItemAnimator(ne9Var);
                return;
            default:
                op9Var.setItemAnimator(ne9Var);
                return;
        }
    }
}
