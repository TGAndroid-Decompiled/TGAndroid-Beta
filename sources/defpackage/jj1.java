package defpackage;
public final class jj1 implements Runnable {
    public final byte a;
    public final sj1 b;

    public jj1(sj1 sj1Var, byte b) {
        this.a = b;
        this.b = sj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sj1 sj1Var = this.b;
        switch (b) {
            case 0:
                sj1Var.m0(true);
                return;
            case 1:
                sj1Var.y = null;
                sj1Var.E = null;
                sj1Var.m0 = null;
                sj1Var.n0 = null;
                sj1Var.p0 = null;
                sj1Var.o0 = null;
                sj1Var.q0 = 0.0d;
                sj1Var.j0(false, true);
                sj1Var.e.n(null, null, sj1Var.s, null);
                sj1Var.h.setAnimation(sj1Var.K);
                sj1Var.K.I(0);
                return;
            case 2:
                sj1Var.k0 = true;
                sj1Var.n0();
                return;
            case 3:
                sj1Var.m0(false);
                smc smcVar = sj1Var.u0;
                if (smcVar != null) {
                    smcVar.a(sj1Var, Long.valueOf(sj1Var.j0));
                    return;
                }
                return;
            case 4:
                sj1Var.m0(false);
                smc smcVar2 = sj1Var.u0;
                if (smcVar2 != null) {
                    smcVar2.a(sj1Var, Long.valueOf(sj1Var.j0));
                    return;
                }
                return;
            default:
                sj1Var.k0 = true;
                if (sj1Var.x.length() > 0) {
                    sj1Var.d0(sj1Var.x.getText().toString());
                }
                sj1Var.n0();
                return;
        }
    }
}
