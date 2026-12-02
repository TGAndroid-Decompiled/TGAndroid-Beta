package defpackage;
public final class vm1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final int c;

    public vm1(bw1 bw1Var, int i, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.a9(i);
                return;
            case 1:
                bw1Var.b9(i);
                return;
            case 2:
                bw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                bw1Var.C8(i);
                return;
            case 5:
                bw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 6:
                bw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 7:
                bw1Var.B8(i);
                return;
            case 8:
                bw1Var.G9(i);
                return;
            default:
                bw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
