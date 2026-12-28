package defpackage;
public final class ot3 implements Runnable {
    public final byte a;
    public final ut3 b;

    public ot3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                ut3Var.b();
                return;
            case 1:
                ut3Var.e = false;
                rt3 rt3Var = ut3Var.s;
                if (rt3Var != null) {
                    rt3Var.a(true);
                    ut3Var.s = null;
                }
                tt3 tt3Var = ut3Var.n;
                if (tt3Var != null) {
                    tt3Var.a();
                }
                ut3Var.c = false;
                ut3Var.d();
                return;
            default:
                if (ut3Var.c && ut3Var.r != null) {
                    ut3Var.n.b(2131624012, 3500, ki6.N0("VideoConvertFail"));
                    ut3Var.c = false;
                    ut3Var.d();
                    return;
                }
                return;
        }
    }
}
