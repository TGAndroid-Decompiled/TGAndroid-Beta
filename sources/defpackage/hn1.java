package defpackage;
public final class hn1 implements Runnable {
    public final byte a;
    public final kw1 b;
    public final int c;

    public hn1(kw1 kw1Var, int i, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.a9(i);
                return;
            case 1:
                kw1Var.b9(i);
                return;
            case 2:
                kw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                return;
            case 4:
                kw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                kw1Var.C8(i);
                return;
            case 6:
                kw1Var.B8(i);
                return;
            case 7:
                kw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                kw1Var.G9(i);
                return;
            default:
                kw1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
