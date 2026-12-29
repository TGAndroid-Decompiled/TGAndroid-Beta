package defpackage;
public final class pt3 implements Runnable {
    public final byte a;
    public final vt3 b;

    public pt3(vt3 vt3Var, byte b) {
        this.a = b;
        this.b = vt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vt3 vt3Var = this.b;
        switch (b) {
            case 0:
                vt3Var.b();
                return;
            case 1:
                vt3Var.e = false;
                st3 st3Var = vt3Var.s;
                if (st3Var != null) {
                    st3Var.a(true);
                    vt3Var.s = null;
                }
                ut3 ut3Var = vt3Var.n;
                if (ut3Var != null) {
                    ut3Var.a();
                }
                vt3Var.c = false;
                vt3Var.d();
                return;
            default:
                if (vt3Var.c && vt3Var.r != null) {
                    vt3Var.n.b(2131624012, 3500, fj6.N0("VideoConvertFail"));
                    vt3Var.c = false;
                    vt3Var.d();
                    return;
                }
                return;
        }
    }
}
