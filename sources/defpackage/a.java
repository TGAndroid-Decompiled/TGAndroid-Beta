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
                    uk5 uk5Var = b1Var.u2;
                    if (uk5Var != null) {
                        uk5Var.f(true);
                        b1Var.u2 = null;
                    }
                    uk5 uk5Var2 = new uk5(b1Var.getContext(), 1);
                    b1Var.u2 = uk5Var2;
                    uk5Var2.s();
                    b1Var.u2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                    b1Var.u2.r(20.0f);
                    b1Var.u2.t(ul.M(12.0f), ul.M(4.0f), svb.r1(0.25f, -16777216));
                    b1Var.u2.u(fg6.M0(2131754997, null));
                    if (qo2.h(svb.w0(svb.d6, b1Var.H0)) < 0.5d) {
                        b1Var.u2.i(956301311);
                        uk5 uk5Var3 = b1Var.u2;
                        uk5Var3.I.u(-1);
                        uk5Var3.K.setColor(-1);
                        b1Var.u2.t(ul.M(12.0f), ul.M(4.0f), svb.r1(0.12f, -16777216));
                    }
                    b1Var.u2.o(0.5f, 0.0f);
                    uk5 uk5Var4 = b1Var.u2;
                    uk5Var4.d = 8000L;
                    b1Var.b.addView(uk5Var4, n0f.d(-1, 200.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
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
                ul.G3(b1Var.t2.d);
                return;
            default:
                b1Var.h1(0, 0, false);
                b1Var.dismiss();
                return;
        }
    }
}
