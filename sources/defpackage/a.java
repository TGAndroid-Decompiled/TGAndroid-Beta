package defpackage;
public final class a implements Runnable {
    public final byte a;
    public final b1 b;

    public a(b1 b1Var, byte b) {
        this.a = b;
        this.b = b1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b1 b1Var = this.b;
        switch (b) {
            case 0:
                a1 a1Var = b1Var.q2;
                if (a1Var == null || a1Var.getSelectedTone() == null) {
                    fk5 fk5Var = b1Var.u2;
                    if (fk5Var != null) {
                        fk5Var.f(true);
                        b1Var.u2 = null;
                    }
                    fk5 fk5Var2 = new fk5(b1Var.getContext(), 1);
                    b1Var.u2 = fk5Var2;
                    fk5Var2.s();
                    b1Var.u2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                    b1Var.u2.r(20.0f);
                    b1Var.u2.t(ol.M(12.0f), ol.M(4.0f), xtb.p1(0.25f, -16777216));
                    b1Var.u2.u(pf6.M0(2131754997, null));
                    if (lo2.h(xtb.v0(xtb.d6, b1Var.H0)) < 0.5d) {
                        b1Var.u2.i(956301311);
                        fk5 fk5Var3 = b1Var.u2;
                        fk5Var3.I.u(-1);
                        fk5Var3.K.setColor(-1);
                        b1Var.u2.t(ol.M(12.0f), ol.M(4.0f), xtb.p1(0.12f, -16777216));
                    }
                    b1Var.u2.o(0.5f, 0.0f);
                    fk5 fk5Var4 = b1Var.u2;
                    fk5Var4.d = 8000L;
                    b1Var.b.addView(fk5Var4, tye.d(-1, 200.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
                    b1Var.u2.w();
                    b1Var.e1(true);
                    b1Var.j1.getViewTreeObserver().addOnPreDrawListener(new z(b1Var, b1Var.u2, (byte) 0));
                    return;
                }
                return;
            case 1:
                if (!b1Var.D2) {
                    b1Var.w2.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (b1Var.D2) {
                    b1Var.v2.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ol.F3(b1Var.t2.d);
                return;
            default:
                b1Var.h1(0, 0, false);
                b1Var.dismiss();
                return;
        }
    }
}
