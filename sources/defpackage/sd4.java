package defpackage;
public final class sd4 implements Runnable {
    public final byte a;
    public final zd4 b;
    public final yd4 c;

    public sd4(zd4 zd4Var, yd4 yd4Var, byte b) {
        this.a = b;
        this.b = zd4Var;
        this.c = yd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yd4 yd4Var = this.c;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                zd4Var.k(yd4Var, null);
                yd4Var.f.freeResources();
                return;
            default:
                yd4Var.l = null;
                zd4Var.H0.remove(yd4Var);
                yd4Var.k = true;
                return;
        }
    }
}
