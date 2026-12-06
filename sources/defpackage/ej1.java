package defpackage;
public final class ej1 implements Runnable {
    public final byte a;
    public final nj1 b;

    public ej1(nj1 nj1Var, byte b) {
        this.a = b;
        this.b = nj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nj1 nj1Var = this.b;
        switch (b) {
            case 0:
                nj1Var.m0(true);
                return;
            case 1:
                nj1Var.l0 = true;
                nj1Var.n0();
                return;
            case 2:
                nj1Var.E = null;
                nj1Var.F = null;
                nj1Var.n0 = null;
                nj1Var.o0 = null;
                nj1Var.q0 = null;
                nj1Var.p0 = null;
                nj1Var.r0 = 0.0d;
                nj1Var.j0(false, true);
                nj1Var.f.n(null, null, nj1Var.w, null);
                nj1Var.n.setAnimation(nj1Var.L);
                nj1Var.L.I(0);
                return;
            default:
                nj1Var.l0 = true;
                if (nj1Var.y.length() > 0) {
                    nj1Var.e0(nj1Var.y.getText().toString());
                }
                nj1Var.n0();
                return;
        }
    }
}
