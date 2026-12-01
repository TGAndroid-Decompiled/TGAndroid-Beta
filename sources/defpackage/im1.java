package defpackage;
public final class im1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final int c;

    public im1(ov1 ov1Var, int i, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.a9(i);
                return;
            case 1:
                ov1Var.b9(i);
                return;
            case 2:
                ov1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.K(this.c, 0, 0, 0, false, true);
                return;
            case 4:
                ov1Var.C8(i);
                return;
            case 5:
                ov1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 6:
                ov1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 7:
                ov1Var.B8(i);
                return;
            case 8:
                ov1Var.G9(i);
                return;
            default:
                ov1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
