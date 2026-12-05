package defpackage;
public final class pf6 implements Runnable {
    public final byte a;
    public final ag6 b;
    public final int c;

    public pf6(ag6 ag6Var, int i, byte b) {
        this.a = b;
        this.b = ag6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                ag6Var.P = false;
                ag6Var.j(i);
                return;
            case 1:
                ag6Var.P = false;
                ag6Var.j(i);
                return;
            case 2:
                ag6Var.Z0(i, null, true, null);
                return;
            default:
                ag6Var.Z0(i, null, true, null);
                return;
        }
    }
}
