package defpackage;
public final class uf6 implements Runnable {
    public final byte a;
    public final fg6 b;
    public final int c;

    public uf6(fg6 fg6Var, int i, byte b) {
        this.a = b;
        this.b = fg6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fg6 fg6Var = this.b;
        switch (b) {
            case 0:
                fg6Var.P = false;
                fg6Var.j(i);
                return;
            case 1:
                fg6Var.P = false;
                fg6Var.j(i);
                return;
            case 2:
                fg6Var.Z0(i, null, true, null);
                return;
            default:
                fg6Var.Z0(i, null, true, null);
                return;
        }
    }
}
