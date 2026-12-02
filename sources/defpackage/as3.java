package defpackage;
public final class as3 implements Runnable {
    public final byte a;
    public final gs3 b;

    public as3(gs3 gs3Var, byte b) {
        this.a = b;
        this.b = gs3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gs3 gs3Var = this.b;
        switch (b) {
            case 0:
                gs3Var.b();
                return;
            case 1:
                gs3Var.e = false;
                ds3 ds3Var = gs3Var.s;
                if (ds3Var != null) {
                    ds3Var.a(true);
                    gs3Var.s = null;
                }
                fs3 fs3Var = gs3Var.n;
                if (fs3Var != null) {
                    fs3Var.a();
                }
                gs3Var.c = false;
                gs3Var.d();
                return;
            default:
                if (gs3Var.c && gs3Var.r != null) {
                    gs3Var.n.b(2131624012, 3500, pf6.N0("VideoConvertFail"));
                    gs3Var.c = false;
                    gs3Var.d();
                    return;
                }
                return;
        }
    }
}
