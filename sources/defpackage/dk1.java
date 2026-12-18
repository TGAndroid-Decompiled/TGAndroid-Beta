package defpackage;
public final class dk1 implements Runnable {
    public final byte a;
    public final mk1 b;

    public dk1(mk1 mk1Var, byte b) {
        this.a = b;
        this.b = mk1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk1 mk1Var = this.b;
        switch (b) {
            case 0:
                mk1Var.s0(true);
                return;
            case 1:
                mk1Var.y = null;
                mk1Var.H = null;
                mk1Var.p0 = null;
                mk1Var.q0 = null;
                mk1Var.s0 = null;
                mk1Var.r0 = null;
                mk1Var.t0 = 0.0d;
                mk1Var.p0(false, true);
                mk1Var.e.m(null, null, mk1Var.s, null);
                mk1Var.h.setAnimation(mk1Var.N);
                mk1Var.N.I(0);
                return;
            case 2:
                mk1Var.n0 = true;
                mk1Var.t0();
                return;
            case 3:
                mk1Var.s0(false);
                rvc rvcVar = mk1Var.x0;
                if (rvcVar != null) {
                    rvcVar.a(mk1Var, Long.valueOf(mk1Var.m0));
                    return;
                }
                return;
            case 4:
                mk1Var.s0(false);
                rvc rvcVar2 = mk1Var.x0;
                if (rvcVar2 != null) {
                    rvcVar2.a(mk1Var, Long.valueOf(mk1Var.m0));
                    return;
                }
                return;
            default:
                mk1Var.n0 = true;
                if (mk1Var.x.length() > 0) {
                    mk1Var.j0(mk1Var.x.getText().toString());
                }
                mk1Var.t0();
                return;
        }
    }
}
