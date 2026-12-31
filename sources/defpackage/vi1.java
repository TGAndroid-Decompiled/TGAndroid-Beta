package defpackage;
public final class vi1 implements Runnable {
    public final byte a;
    public final ej1 b;

    public vi1(ej1 ej1Var, byte b) {
        this.a = b;
        this.b = ej1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ej1 ej1Var = this.b;
        switch (b) {
            case 0:
                ej1Var.y = null;
                ej1Var.H = null;
                ej1Var.p0 = null;
                ej1Var.q0 = null;
                ej1Var.s0 = null;
                ej1Var.r0 = null;
                ej1Var.t0 = 0.0d;
                ej1Var.p0(false, true);
                ej1Var.e.n(null, null, ej1Var.s, null);
                ej1Var.h.setAnimation(ej1Var.N);
                ej1Var.N.I(0);
                return;
            case 1:
                ej1Var.n0 = true;
                ej1Var.t0();
                return;
            case 2:
                ej1Var.s0(false);
                rjf rjfVar = ej1Var.x0;
                if (rjfVar != null) {
                    rjfVar.a(ej1Var, Long.valueOf(ej1Var.m0));
                    return;
                }
                return;
            case 3:
                ej1Var.s0(false);
                rjf rjfVar2 = ej1Var.x0;
                if (rjfVar2 != null) {
                    rjfVar2.a(ej1Var, Long.valueOf(ej1Var.m0));
                    return;
                }
                return;
            case 4:
                ej1Var.s0(true);
                return;
            default:
                ej1Var.n0 = true;
                if (ej1Var.x.length() > 0) {
                    ej1Var.j0(ej1Var.x.getText().toString());
                }
                ej1Var.t0();
                return;
        }
    }
}
