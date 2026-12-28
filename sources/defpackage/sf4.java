package defpackage;
public final class sf4 implements Runnable {
    public final byte a;
    public final zf4 b;
    public final yf4 c;

    public sf4(zf4 zf4Var, yf4 yf4Var, byte b) {
        this.a = b;
        this.b = zf4Var;
        this.c = yf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yf4 yf4Var = this.c;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                zf4Var.n(yf4Var, null);
                yf4Var.f.freeResources();
                return;
            default:
                yf4Var.m = null;
                zf4Var.E0.remove(yf4Var);
                yf4Var.l = true;
                return;
        }
    }
}
