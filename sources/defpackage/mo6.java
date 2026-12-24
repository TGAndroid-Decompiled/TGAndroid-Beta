package defpackage;
public final class mo6 implements Runnable {
    public final byte a;
    public final xo6 b;
    public final int c;

    public mo6(xo6 xo6Var, int i, byte b) {
        this.a = b;
        this.b = xo6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xo6 xo6Var = this.b;
        switch (b) {
            case 0:
                xo6Var.P = false;
                xo6Var.j(i);
                return;
            case 1:
                xo6Var.P = false;
                xo6Var.j(i);
                return;
            case 2:
                xo6Var.Z0(i, null, true, null);
                return;
            default:
                xo6Var.Z0(i, null, true, null);
                return;
        }
    }
}
