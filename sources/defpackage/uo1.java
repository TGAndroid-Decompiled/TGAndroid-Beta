package defpackage;
public final class uo1 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final int c;

    public uo1(wx1 wx1Var, int i, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.i9(i);
                return;
            case 1:
                wx1Var.j9(i);
                return;
            case 2:
                wx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                wx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                wx1Var.K8(i);
                return;
            case 6:
                wx1Var.J8(i);
                return;
            case 7:
                wx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                wx1Var.O9(i);
                return;
            default:
                wx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
