package defpackage;
public final class ic6 implements Runnable {
    public final byte a;
    public final sc6 b;
    public final int c;

    public ic6(sc6 sc6Var, int i, byte b) {
        this.a = b;
        this.b = sc6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                sc6Var.P = false;
                sc6Var.j(i);
                return;
            case 1:
                sc6Var.P = false;
                sc6Var.j(i);
                return;
            case 2:
                sc6Var.Z0(i, null, true, null);
                return;
            default:
                sc6Var.Z0(i, null, true, null);
                return;
        }
    }
}
