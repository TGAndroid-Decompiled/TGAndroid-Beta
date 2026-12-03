package defpackage;

import android.os.Build;
public final class bn6 implements Runnable {
    public final byte a;
    public final gn6 b;

    public bn6(gn6 gn6Var, byte b) {
        this.a = b;
        this.b = gn6Var;
    }

    @Override
    public final void run() {
        c35 c35Var;
        f35[] f35VarArr;
        byte b = this.a;
        gn6 gn6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (c35Var = gn6Var.X) != null) {
                    c35Var.c.d = 0L;
                    gn6Var.Y.c.d = 0L;
                    gn6Var.d0();
                    return;
                }
                return;
            case 1:
                gn6Var.p0();
                return;
            case 2:
                ja1.k0(gn6Var);
                return;
            case 3:
                gn6Var.q0();
                return;
            case 4:
                new up7(gn6Var, gn6Var.getParentActivity()).show();
                return;
            case 5:
                gn6Var.presentFragment(new ja1(zt2.k("needFinishFragment", false)));
                return;
            case 6:
                gn6Var.h0();
                return;
            case 7:
                gn6Var.i0(false);
                return;
            case 8:
                if (gn6Var.getParentActivity() != null && (f35VarArr = gn6Var.O) != null) {
                    f35 f35Var = f35VarArr[5];
                    float width = ((f35Var.getWidth() / 2.0f) + (gn6Var.b.getWidth() - ((f35Var.getX() + gn6Var.J.getX()) + f35Var.getWidth()))) / pl.p;
                    gk5 gk5Var = new gk5(gn6Var.getParentActivity(), 3);
                    gn6Var.U = gk5Var;
                    gk5Var.setTranslationY(pl.M(4.0f) + (-gn6Var.P));
                    gn6Var.U.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                    gn6Var.U.q(false);
                    gn6Var.U.j(true);
                    gn6Var.U.u(qf6.M0(2131743937, null));
                    gn6Var.U.o(1.0f, (-width) + 7.33f);
                    gn6Var.b.addView(gn6Var.U, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    gk5 gk5Var2 = gn6Var.U;
                    gk5Var2.r0 = new bn6(gn6Var, (byte) 9);
                    gk5Var2.d = 8000L;
                    gk5Var2.w();
                    ik5.r.b();
                    return;
                }
                return;
            default:
                pl.D2(gn6Var.U);
                return;
        }
    }
}
