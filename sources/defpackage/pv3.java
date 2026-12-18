package defpackage;
public final class pv3 implements Runnable {
    public final byte a;
    public final vv3 b;

    public pv3(vv3 vv3Var, byte b) {
        this.a = b;
        this.b = vv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vv3 vv3Var = this.b;
        switch (b) {
            case 0:
                vv3Var.b();
                return;
            case 1:
                vv3Var.e = false;
                sv3 sv3Var = vv3Var.s;
                if (sv3Var != null) {
                    sv3Var.a(true);
                    vv3Var.s = null;
                }
                uv3 uv3Var = vv3Var.n;
                if (uv3Var != null) {
                    uv3Var.a();
                }
                vv3Var.c = false;
                vv3Var.d();
                return;
            default:
                if (vv3Var.c && vv3Var.r != null) {
                    vv3Var.n.b(2131624012, 3500, on6.N0("VideoConvertFail"));
                    vv3Var.c = false;
                    vv3Var.d();
                    return;
                }
                return;
        }
    }
}
