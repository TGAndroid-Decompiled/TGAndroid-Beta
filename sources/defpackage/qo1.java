package defpackage;
public final class qo1 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final int c;

    public qo1(rx1 rx1Var, int i, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.l9(i);
                return;
            case 1:
                rx1Var.m9(i);
                return;
            case 2:
                rx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                rx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                rx1Var.N8(i);
                return;
            case 6:
                rx1Var.M8(i);
                return;
            case 7:
                rx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                rx1Var.R9(i);
                return;
            default:
                rx1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
