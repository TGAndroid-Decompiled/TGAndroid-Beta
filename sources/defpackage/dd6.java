package defpackage;
public final class dd6 implements Runnable {
    public final byte a;
    public final nd6 b;
    public final int c;

    public dd6(nd6 nd6Var, int i, byte b) {
        this.a = b;
        this.b = nd6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nd6 nd6Var = this.b;
        switch (b) {
            case 0:
                nd6Var.P = false;
                nd6Var.j(i);
                return;
            case 1:
                nd6Var.P = false;
                nd6Var.j(i);
                return;
            case 2:
                nd6Var.Z0(i, null, true, null);
                return;
            default:
                nd6Var.Z0(i, null, true, null);
                return;
        }
    }
}
