package defpackage;
public final class rj4 implements Runnable {
    public final byte a;
    public final yj4 b;
    public final xj4 c;

    public rj4(yj4 yj4Var, xj4 xj4Var, byte b) {
        this.a = b;
        this.b = yj4Var;
        this.c = xj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xj4 xj4Var = this.c;
        yj4 yj4Var = this.b;
        switch (b) {
            case 0:
                yj4Var.k(xj4Var, null);
                xj4Var.f.freeResources();
                return;
            default:
                xj4Var.l = null;
                yj4Var.I0.remove(xj4Var);
                xj4Var.k = true;
                return;
        }
    }
}
