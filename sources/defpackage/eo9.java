package defpackage;
public final class eo9 implements Runnable {
    public final byte a;
    public final op9 b;
    public final int c;

    public eo9(op9 op9Var, int i, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                op9Var.l4(i);
                return;
            case 1:
                op9Var.k4(i);
                return;
            case 2:
                op9Var.m4(i);
                return;
            default:
                op9Var.scrollBy(0, i);
                return;
        }
    }
}
