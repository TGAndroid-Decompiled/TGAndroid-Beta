package defpackage;
public final class en1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final int c;

    public en1(hw1 hw1Var, int i, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.b9(i);
                return;
            case 1:
                hw1Var.c9(i);
                return;
            case 2:
                hw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                hw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                hw1Var.D8(i);
                return;
            case 6:
                hw1Var.C8(i);
                return;
            case 7:
                hw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                hw1Var.H9(i);
                return;
            default:
                hw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
