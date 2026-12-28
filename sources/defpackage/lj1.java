package defpackage;
public final class lj1 implements Runnable {
    public final byte a;
    public final uj1 b;

    public lj1(uj1 uj1Var, byte b) {
        this.a = b;
        this.b = uj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uj1 uj1Var = this.b;
        switch (b) {
            case 0:
                uj1Var.y = null;
                uj1Var.H = null;
                uj1Var.p0 = null;
                uj1Var.q0 = null;
                uj1Var.s0 = null;
                uj1Var.r0 = null;
                uj1Var.t0 = 0.0d;
                uj1Var.q0(false, true);
                uj1Var.e.m(null, null, uj1Var.s, null);
                uj1Var.h.setAnimation(uj1Var.N);
                uj1Var.N.I(0);
                return;
            case 1:
                uj1Var.n0 = true;
                uj1Var.u0();
                return;
            case 2:
                uj1Var.t0(false);
                w7f w7fVar = uj1Var.x0;
                if (w7fVar != null) {
                    w7fVar.a(uj1Var, Long.valueOf(uj1Var.m0));
                    return;
                }
                return;
            case 3:
                uj1Var.t0(false);
                w7f w7fVar2 = uj1Var.x0;
                if (w7fVar2 != null) {
                    w7fVar2.a(uj1Var, Long.valueOf(uj1Var.m0));
                    return;
                }
                return;
            case 4:
                uj1Var.t0(true);
                return;
            default:
                uj1Var.n0 = true;
                if (uj1Var.x.length() > 0) {
                    uj1Var.k0(uj1Var.x.getText().toString());
                }
                uj1Var.u0();
                return;
        }
    }
}
