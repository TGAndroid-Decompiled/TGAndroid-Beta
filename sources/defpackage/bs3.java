package defpackage;
public final class bs3 implements Runnable {
    public final byte a;
    public final hs3 b;

    public bs3(hs3 hs3Var, byte b) {
        this.a = b;
        this.b = hs3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                hs3Var.b();
                return;
            case 1:
                hs3Var.e = false;
                es3 es3Var = hs3Var.s;
                if (es3Var != null) {
                    es3Var.a(true);
                    hs3Var.s = null;
                }
                gs3 gs3Var = hs3Var.n;
                if (gs3Var != null) {
                    gs3Var.a();
                }
                hs3Var.c = false;
                hs3Var.d();
                return;
            default:
                if (hs3Var.c && hs3Var.r != null) {
                    hs3Var.n.b(2131624012, 3500, qf6.N0("VideoConvertFail"));
                    hs3Var.c = false;
                    hs3Var.d();
                    return;
                }
                return;
        }
    }
}
