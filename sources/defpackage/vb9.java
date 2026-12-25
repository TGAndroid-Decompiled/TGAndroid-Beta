package defpackage;
public final class vb9 implements Runnable {
    public final byte a;
    public final yb9 b;
    public final int c;

    public vb9(yb9 yb9Var, int i, byte b) {
        this.a = b;
        this.b = yb9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yb9 yb9Var = this.b;
        switch (b) {
            case 0:
                yb9Var.b.f(i, yb9Var.d.i(i));
                return;
            default:
                yb9Var.b.f(i, yb9Var.d.i(i));
                return;
        }
    }
}
