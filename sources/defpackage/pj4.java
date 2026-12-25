package defpackage;
public final class pj4 implements Runnable {
    public final byte a;
    public final wj4 b;
    public final vj4 c;

    public pj4(wj4 wj4Var, vj4 vj4Var, byte b) {
        this.a = b;
        this.b = wj4Var;
        this.c = vj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vj4 vj4Var = this.c;
        wj4 wj4Var = this.b;
        switch (b) {
            case 0:
                wj4Var.k(vj4Var, null);
                vj4Var.f.freeResources();
                return;
            default:
                vj4Var.l = null;
                wj4Var.I0.remove(vj4Var);
                vj4Var.k = true;
                return;
        }
    }
}
