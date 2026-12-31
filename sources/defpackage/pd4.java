package defpackage;
public final class pd4 implements Runnable {
    public final byte a;
    public final wd4 b;
    public final vd4 c;

    public pd4(wd4 wd4Var, vd4 vd4Var, byte b) {
        this.a = b;
        this.b = wd4Var;
        this.c = vd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vd4 vd4Var = this.c;
        wd4 wd4Var = this.b;
        switch (b) {
            case 0:
                wd4Var.n(vd4Var, null);
                vd4Var.f.freeResources();
                return;
            default:
                vd4Var.m = null;
                wd4Var.E0.remove(vd4Var);
                vd4Var.l = true;
                return;
        }
    }
}
