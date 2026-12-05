package defpackage;
public final class cs3 implements Runnable {
    public final byte a;
    public final is3 b;

    public cs3(is3 is3Var, byte b) {
        this.a = b;
        this.b = is3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        is3 is3Var = this.b;
        switch (b) {
            case 0:
                is3Var.b();
                return;
            case 1:
                is3Var.e = false;
                fs3 fs3Var = is3Var.s;
                if (fs3Var != null) {
                    fs3Var.a(true);
                    is3Var.s = null;
                }
                hs3 hs3Var = is3Var.n;
                if (hs3Var != null) {
                    hs3Var.a();
                }
                is3Var.c = false;
                is3Var.d();
                return;
            default:
                if (is3Var.c && is3Var.r != null) {
                    is3Var.n.b(2131624012, 3500, ag6.N0("VideoConvertFail"));
                    is3Var.c = false;
                    is3Var.d();
                    return;
                }
                return;
        }
    }
}
