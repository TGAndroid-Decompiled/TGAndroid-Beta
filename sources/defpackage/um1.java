package defpackage;
public final class um1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final int c;

    public um1(zv1 zv1Var, int i, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.b9(i);
                return;
            case 1:
                zv1Var.c9(i);
                return;
            case 2:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.J(this.c, 0, 0, 0, false, true);
                return;
            case 4:
                zv1Var.D8(i);
                return;
            case 5:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 6:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 7:
                zv1Var.C8(i);
                return;
            case 8:
                zv1Var.H9(i);
                return;
            default:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
