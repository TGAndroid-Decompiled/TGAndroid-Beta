package defpackage;

import android.os.Build;
public final class dv6 implements Runnable {
    public final byte a;
    public final iv6 b;

    public dv6(iv6 iv6Var, byte b) {
        this.a = b;
        this.b = iv6Var;
    }

    @Override
    public final void run() {
        ca5 ca5Var;
        fa5[] fa5VarArr;
        byte b = this.a;
        iv6 iv6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (ca5Var = iv6Var.a0) != null) {
                    ca5Var.c.d = 0L;
                    iv6Var.b0.c.d = 0L;
                    iv6Var.k0();
                    return;
                }
                return;
            case 1:
                cm.E2(iv6Var.X);
                return;
            case 2:
                iv6Var.w0();
                return;
            case 3:
                nb1.r0(iv6Var);
                return;
            case 4:
                iv6Var.x0();
                return;
            case 5:
                new jy7(iv6Var, iv6Var.getParentActivity()).show();
                return;
            case 6:
                iv6Var.presentFragment(new nb1(xv2.m("needFinishFragment", false)));
                return;
            case 7:
                iv6Var.o0();
                return;
            case 8:
                iv6Var.p0(false);
                return;
            default:
                if (iv6Var.getParentActivity() != null && (fa5VarArr = iv6Var.R) != null) {
                    fa5 fa5Var = fa5VarArr[5];
                    float width = ((fa5Var.getWidth() / 2.0f) + (iv6Var.b.getWidth() - ((fa5Var.getX() + iv6Var.M.getX()) + fa5Var.getWidth()))) / cm.p;
                    pr5 pr5Var = new pr5(iv6Var.getParentActivity(), 3);
                    iv6Var.X = pr5Var;
                    pr5Var.setTranslationY(cm.M(4.0f) + (-iv6Var.S));
                    iv6Var.X.setPadding(cm.M(7.33f), 0, cm.M(7.33f), 0);
                    iv6Var.X.r(false);
                    iv6Var.X.j(true);
                    iv6Var.X.v(on6.M0(2131743821, null));
                    iv6Var.X.p(1.0f, (-width) + 7.33f);
                    iv6Var.b.addView(iv6Var.X, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    pr5 pr5Var2 = iv6Var.X;
                    pr5Var2.u0 = new dv6(iv6Var, (byte) 1);
                    pr5Var2.d = 8000L;
                    pr5Var2.x();
                    rr5.r.b();
                    return;
                }
                return;
        }
    }
}
