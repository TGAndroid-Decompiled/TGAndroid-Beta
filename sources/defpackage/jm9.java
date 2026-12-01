package defpackage;
public final class jm9 implements Runnable {
    public final byte a;
    public final xk9 b;
    public final int c;

    public jm9(xk9 xk9Var, int i, byte b) {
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
                xk9Var.O();
                xk9Var.setSelection(Math.max(0, Math.min(i, xk9Var.length())));
                return;
            case 1:
                xk9Var.O();
                xk9Var.setSelection(Math.max(0, Math.min(i, xk9Var.length())));
                return;
            case 2:
                xk9Var.O();
                xk9Var.setSelection(Math.max(0, Math.min(i, xk9Var.length())));
                return;
            case 3:
                xk9Var.O();
                xk9Var.setSelection(Math.min(i, xk9Var.length()));
                return;
            default:
                xk9Var.O();
                xk9Var.setSelection(Math.max(0, Math.min(i, xk9Var.length())));
                return;
        }
    }
}
