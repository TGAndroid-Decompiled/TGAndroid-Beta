package defpackage;

import android.os.Build;
public final class gw6 implements Runnable {
    public final byte a;
    public final lw6 b;

    public gw6(lw6 lw6Var, byte b) {
        this.a = b;
        this.b = lw6Var;
    }

    @Override
    public final void run() {
        fb5 fb5Var;
        ib5[] ib5VarArr;
        byte b = this.a;
        lw6 lw6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (fb5Var = lw6Var.a0) != null) {
                    fb5Var.c.d = 0L;
                    lw6Var.b0.c.d = 0L;
                    lw6Var.l0();
                    return;
                }
                return;
            case 1:
                an.F2(lw6Var.X);
                return;
            case 2:
                lw6Var.x0();
                return;
            case 3:
                gc1.s0(lw6Var);
                return;
            case 4:
                lw6Var.y0();
                return;
            case 5:
                new rz7(lw6Var, lw6Var.getParentActivity()).show();
                return;
            case 6:
                lw6Var.presentFragment(new gc1(sw2.m("needFinishFragment", false)));
                return;
            case 7:
                lw6Var.p0();
                return;
            case 8:
                lw6Var.q0(false);
                return;
            default:
                if (lw6Var.getParentActivity() != null && (ib5VarArr = lw6Var.R) != null) {
                    ib5 ib5Var = ib5VarArr[5];
                    float width = ((ib5Var.getWidth() / 2.0f) + (lw6Var.b.getWidth() - ((ib5Var.getX() + lw6Var.M.getX()) + ib5Var.getWidth()))) / an.p;
                    ns5 ns5Var = new ns5(lw6Var.getParentActivity(), 3);
                    lw6Var.X = ns5Var;
                    ns5Var.setTranslationY(an.M(4.0f) + (-lw6Var.S));
                    lw6Var.X.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                    lw6Var.X.r(false);
                    lw6Var.X.j(true);
                    lw6Var.X.v(qo6.M0(2131743750, null));
                    lw6Var.X.p(1.0f, (-width) + 7.33f);
                    lw6Var.b.addView(lw6Var.X, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ns5 ns5Var2 = lw6Var.X;
                    ns5Var2.u0 = new gw6(lw6Var, (byte) 1);
                    ns5Var2.d = 8000L;
                    ns5Var2.y();
                    ps5.r.b();
                    return;
                }
                return;
        }
    }
}
