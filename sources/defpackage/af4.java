package defpackage;
public final class af4 implements Runnable {
    public final byte a;
    public final hf4 b;
    public final gf4 c;

    public af4(hf4 hf4Var, gf4 gf4Var, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = gf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gf4 gf4Var = this.c;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                hf4Var.k(gf4Var, null);
                gf4Var.f.freeResources();
                return;
            default:
                gf4Var.l = null;
                hf4Var.H0.remove(gf4Var);
                gf4Var.k = true;
                return;
        }
    }
}
