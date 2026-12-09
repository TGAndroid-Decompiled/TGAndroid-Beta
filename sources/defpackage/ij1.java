package defpackage;
public final class ij1 implements Runnable {
    public final byte a;
    public final rj1 b;

    public ij1(rj1 rj1Var, byte b) {
        this.a = b;
        this.b = rj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rj1 rj1Var = this.b;
        switch (b) {
            case 0:
                rj1Var.m0(true);
                return;
            case 1:
                rj1Var.l0 = true;
                rj1Var.n0();
                return;
            case 2:
                rj1Var.E = null;
                rj1Var.F = null;
                rj1Var.n0 = null;
                rj1Var.o0 = null;
                rj1Var.q0 = null;
                rj1Var.p0 = null;
                rj1Var.r0 = 0.0d;
                rj1Var.j0(false, true);
                rj1Var.f.n(null, null, rj1Var.w, null);
                rj1Var.n.setAnimation(rj1Var.L);
                rj1Var.L.I(0);
                return;
            default:
                rj1Var.l0 = true;
                if (rj1Var.y.length() > 0) {
                    rj1Var.e0(rj1Var.y.getText().toString());
                }
                rj1Var.n0();
                return;
        }
    }
}
