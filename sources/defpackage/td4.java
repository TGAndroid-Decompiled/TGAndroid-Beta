package defpackage;
public final class td4 implements Runnable {
    public final byte a;
    public final ae4 b;
    public final zd4 c;

    public td4(ae4 ae4Var, zd4 zd4Var, byte b) {
        this.a = b;
        this.b = ae4Var;
        this.c = zd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zd4 zd4Var = this.c;
        ae4 ae4Var = this.b;
        switch (b) {
            case 0:
                ae4Var.k(zd4Var, null);
                zd4Var.f.freeResources();
                return;
            default:
                zd4Var.l = null;
                ae4Var.H0.remove(zd4Var);
                zd4Var.k = true;
                return;
        }
    }
}
