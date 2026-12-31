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
                    wj5 wj5Var = a1Var.x2;
                    if (wj5Var != null) {
                        wj5Var.f(true);
                        a1Var.x2 = null;
                    }
                    wj5 wj5Var2 = new wj5(a1Var.getContext(), 1);
                    a1Var.x2 = wj5Var2;
                    wj5Var2.t();
                    a1Var.x2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                    a1Var.x2.s(20.0f);
                    a1Var.x2.u(pm.M(12.0f), pm.M(4.0f), ave.q1(0.25f, -16777216));
                    a1Var.x2.v(rf6.M0(2131754997, null));
                    if (en2.h(ave.u0(ave.X5, a1Var.K0)) < 0.5d) {
                        a1Var.x2.i(956301311);
                        wj5 wj5Var3 = a1Var.x2;
                        wj5Var3.L.u(-1);
                        wj5Var3.N.setColor(-1);
                        a1Var.x2.u(pm.M(12.0f), pm.M(4.0f), ave.q1(0.12f, -16777216));
                    }
                    a1Var.x2.p(0.5f, 0.0f);
                    wj5 wj5Var4 = a1Var.x2;
                    wj5Var4.d = 8000L;
                    a1Var.b.addView(wj5Var4, g2i.d(-1, 200.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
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
                pm.J3(a1Var.w2.d);
                return;
            default:
                a1Var.i1(0, 0, false);
                a1Var.dismiss();
                return;
        }
    }
}
