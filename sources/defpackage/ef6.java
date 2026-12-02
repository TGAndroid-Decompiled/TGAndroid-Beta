package defpackage;
public final class ef6 implements Runnable {
    public final byte a;
    public final pf6 b;
    public final int c;

    public ef6(pf6 pf6Var, int i, byte b) {
        this.a = b;
        this.b = pf6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pf6 pf6Var = this.b;
        switch (b) {
            case 0:
                pf6Var.P = false;
                pf6Var.j(i);
                return;
            case 1:
                pf6Var.P = false;
                pf6Var.j(i);
                return;
            case 2:
                pf6Var.Z0(i, null, true, null);
                return;
            default:
                pf6Var.Z0(i, null, true, null);
                return;
        }
    }
}
