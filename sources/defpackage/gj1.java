package defpackage;
public final class gj1 implements Runnable {
    public final byte a;
    public final pj1 b;

    public gj1(pj1 pj1Var, byte b) {
        this.a = b;
        this.b = pj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pj1 pj1Var = this.b;
        switch (b) {
            case 0:
                pj1Var.l0(true);
                return;
            case 1:
                pj1Var.y = null;
                pj1Var.E = null;
                pj1Var.m0 = null;
                pj1Var.n0 = null;
                pj1Var.p0 = null;
                pj1Var.o0 = null;
                pj1Var.q0 = 0.0d;
                pj1Var.i0(false, true);
                pj1Var.e.n(null, null, pj1Var.s, null);
                pj1Var.h.setAnimation(pj1Var.K);
                pj1Var.K.I(0);
                return;
            case 2:
                pj1Var.k0 = true;
                pj1Var.m0();
                return;
            case 3:
                pj1Var.l0(false);
                vpc vpcVar = pj1Var.u0;
                if (vpcVar != null) {
                    vpcVar.a(pj1Var, Long.valueOf(pj1Var.j0));
                    return;
                }
                return;
            case 4:
                pj1Var.l0(false);
                vpc vpcVar2 = pj1Var.u0;
                if (vpcVar2 != null) {
                    vpcVar2.a(pj1Var, Long.valueOf(pj1Var.j0));
                    return;
                }
                return;
            default:
                pj1Var.k0 = true;
                if (pj1Var.x.length() > 0) {
                    pj1Var.c0(pj1Var.x.getText().toString());
                }
                pj1Var.m0();
                return;
        }
    }
}
