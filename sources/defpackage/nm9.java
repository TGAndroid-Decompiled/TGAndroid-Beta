package defpackage;
public final class nm9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final int c;

    public nm9(xn9 xn9Var, int i, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.l4(i);
                return;
            case 1:
                xn9Var.k4(i);
                return;
            case 2:
                xn9Var.m4(i);
                return;
            default:
                xn9Var.scrollBy(0, i);
                return;
        }
    }
}
