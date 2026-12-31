package defpackage;
public final class nm1 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final int c;

    public nm1(wu1 wu1Var, int i, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.l9(i);
                return;
            case 1:
                wu1Var.m9(i);
                return;
            case 2:
                wu1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                wu1Var.N8(i);
                return;
            case 5:
                wu1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 6:
                wu1Var.M8(i);
                return;
            case 7:
                wu1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                wu1Var.R9(i);
                return;
            default:
                wu1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
