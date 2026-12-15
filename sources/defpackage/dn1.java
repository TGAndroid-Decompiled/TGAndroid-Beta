package defpackage;
public final class dn1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final int c;

    public dn1(gw1 gw1Var, int i, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.X8(i);
                return;
            case 1:
                gw1Var.Y8(i);
                return;
            case 2:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                gw1Var.z8(i);
                return;
            case 6:
                gw1Var.y8(i);
                return;
            case 7:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                gw1Var.D9(i);
                return;
            default:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
