package defpackage;
public final class gn1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final int c;

    public gn1(yv1 yv1Var, int i, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.l9(i);
                return;
            case 1:
                yv1Var.m9(i);
                return;
            case 2:
                yv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                yv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                yv1Var.N8(i);
                return;
            case 6:
                yv1Var.M8(i);
                return;
            case 7:
                yv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                yv1Var.R9(i);
                return;
            default:
                yv1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
