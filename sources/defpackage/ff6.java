package defpackage;
public final class ff6 implements Runnable {
    public final byte a;
    public final qf6 b;
    public final int c;

    public ff6(qf6 qf6Var, int i, byte b) {
        this.a = b;
        this.b = qf6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qf6 qf6Var = this.b;
        switch (b) {
            case 0:
                qf6Var.P = false;
                qf6Var.j(i);
                return;
            case 1:
                qf6Var.P = false;
                qf6Var.j(i);
                return;
            case 2:
                qf6Var.Z0(i, null, true, null);
                return;
            default:
                qf6Var.Z0(i, null, true, null);
                return;
        }
    }
}
