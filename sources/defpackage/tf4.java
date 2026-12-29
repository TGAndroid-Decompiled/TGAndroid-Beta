package defpackage;
public final class tf4 implements Runnable {
    public final byte a;
    public final ag4 b;
    public final zf4 c;

    public tf4(ag4 ag4Var, zf4 zf4Var, byte b) {
        this.a = b;
        this.b = ag4Var;
        this.c = zf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zf4 zf4Var = this.c;
        ag4 ag4Var = this.b;
        switch (b) {
            case 0:
                ag4Var.n(zf4Var, null);
                zf4Var.f.freeResources();
                return;
            default:
                zf4Var.m = null;
                ag4Var.E0.remove(zf4Var);
                zf4Var.l = true;
                return;
        }
    }
}
