package defpackage;
public final class qw3 implements Runnable {
    public final byte a;
    public final ww3 b;

    public qw3(ww3 ww3Var, byte b) {
        this.a = b;
        this.b = ww3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ww3 ww3Var = this.b;
        switch (b) {
            case 0:
                ww3Var.b();
                return;
            case 1:
                ww3Var.e = false;
                tw3 tw3Var = ww3Var.s;
                if (tw3Var != null) {
                    tw3Var.a(true);
                    ww3Var.s = null;
                }
                vw3 vw3Var = ww3Var.n;
                if (vw3Var != null) {
                    vw3Var.a();
                }
                ww3Var.c = false;
                ww3Var.d();
                return;
            default:
                if (ww3Var.c && ww3Var.r != null) {
                    ww3Var.n.b(2131624012, 3500, qo6.N0("VideoConvertFail"));
                    ww3Var.c = false;
                    ww3Var.d();
                    return;
                }
                return;
        }
    }
}
