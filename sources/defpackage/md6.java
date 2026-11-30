package defpackage;
public final class md6 implements Runnable {
    public final byte a;
    public final xd6 b;
    public final int c;

    public md6(xd6 xd6Var, int i, byte b) {
        this.a = b;
        this.b = xd6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                xd6Var.P = false;
                xd6Var.j(i);
                return;
            case 1:
                xd6Var.P = false;
                xd6Var.j(i);
                return;
            case 2:
                xd6Var.Z0(i, null, true, null);
                return;
            default:
                xd6Var.Z0(i, null, true, null);
                return;
        }
    }
}
