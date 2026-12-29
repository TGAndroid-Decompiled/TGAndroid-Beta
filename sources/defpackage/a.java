package defpackage;
public final class a implements Runnable {
    public final byte a;
    public final a1 b;

    public a(a1 a1Var, byte b) {
        this.a = b;
        this.b = a1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a1 a1Var = this.b;
        switch (b) {
            case 0:
                z0 z0Var = a1Var.t2;
                if (z0Var == null || z0Var.getSelectedTone() == null) {
                    an5 an5Var = a1Var.x2;
                    if (an5Var != null) {
                        an5Var.f(true);
                        a1Var.x2 = null;
                    }
                    an5 an5Var2 = new an5(a1Var.getContext(), 1);
                    a1Var.x2 = an5Var2;
                    an5Var2.t();
                    a1Var.x2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                    a1Var.x2.s(20.0f);
                    a1Var.x2.u(nm.M(12.0f), nm.M(4.0f), yle.q1(0.25f, -16777216));
                    a1Var.x2.v(fj6.M0(2131754997, null));
                    if (so2.h(yle.u0(yle.X5, a1Var.K0)) < 0.5d) {
                        a1Var.x2.i(956301311);
                        an5 an5Var3 = a1Var.x2;
                        an5Var3.L.u(-1);
                        an5Var3.N.setColor(-1);
                        a1Var.x2.u(nm.M(12.0f), nm.M(4.0f), yle.q1(0.12f, -16777216));
                    }
                    a1Var.x2.p(0.5f, 0.0f);
                    an5 an5Var4 = a1Var.x2;
                    an5Var4.d = 8000L;
                    a1Var.b.addView(an5Var4, euh.d(-1, 200.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
                    a1Var.x2.y();
                    a1Var.f1(true);
                    a1Var.m1.getViewTreeObserver().addOnPreDrawListener(new y(a1Var, a1Var.x2, (byte) 0));
                    return;
                }
                return;
            case 1:
                if (!a1Var.G2) {
                    a1Var.z2.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (a1Var.G2) {
                    a1Var.y2.setVisibility(8);
                    return;
                }
                return;
            case 3:
                nm.J3(a1Var.w2.d);
                return;
            default:
                a1Var.i1(0, 0, false);
                a1Var.dismiss();
                return;
        }
    }
}
