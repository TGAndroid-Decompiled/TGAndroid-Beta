package defpackage;
public final class mj1 implements Runnable {
    public final byte a;
    public final vj1 b;

    public mj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vj1 vj1Var = this.b;
        switch (b) {
            case 0:
                vj1Var.y = null;
                vj1Var.H = null;
                vj1Var.p0 = null;
                vj1Var.q0 = null;
                vj1Var.s0 = null;
                vj1Var.r0 = null;
                vj1Var.t0 = 0.0d;
                vj1Var.q0(false, true);
                vj1Var.e.m(null, null, vj1Var.s, null);
                vj1Var.h.setAnimation(vj1Var.N);
                vj1Var.N.I(0);
                return;
            case 1:
                vj1Var.n0 = true;
                vj1Var.u0();
                return;
            case 2:
                vj1Var.t0(false);
                nbf nbfVar = vj1Var.x0;
                if (nbfVar != null) {
                    nbfVar.a(vj1Var, Long.valueOf(vj1Var.m0));
                    return;
                }
                return;
            case 3:
                vj1Var.t0(false);
                nbf nbfVar2 = vj1Var.x0;
                if (nbfVar2 != null) {
                    nbfVar2.a(vj1Var, Long.valueOf(vj1Var.m0));
                    return;
                }
                return;
            case 4:
                vj1Var.t0(true);
                return;
            default:
                vj1Var.n0 = true;
                if (vj1Var.x.length() > 0) {
                    vj1Var.k0(vj1Var.x.getText().toString());
                }
                vj1Var.u0();
                return;
        }
    }
}
