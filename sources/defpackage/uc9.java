package defpackage;
public final class uc9 implements Runnable {
    public final byte a;
    public final xc9 b;
    public final int c;

    public uc9(xc9 xc9Var, int i, byte b) {
        this.a = b;
        this.b = xc9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                xc9Var.b.f(i, xc9Var.d.i(i));
                return;
            default:
                xc9Var.b.f(i, xc9Var.d.i(i));
                return;
        }
    }
}
