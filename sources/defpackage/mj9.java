package defpackage;
public final class mj9 implements Runnable {
    public final byte a;
    public final xk9 b;
    public final int c;

    public mj9(xk9 xk9Var, int i, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                xk9Var.h4(i);
                return;
            case 1:
                xk9Var.g4(i);
                return;
            case 2:
                xk9Var.i4(i);
                return;
            default:
                xk9Var.scrollBy(0, i);
                return;
        }
    }
}
