package defpackage;

import android.os.Build;
public final class up6 implements Runnable {
    public final byte a;
    public final zp6 b;

    public up6(zp6 zp6Var, byte b) {
        this.a = b;
        this.b = zp6Var;
    }

    @Override
    public final void run() {
        n55 n55Var;
        q55[] q55VarArr;
        byte b = this.a;
        zp6 zp6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (n55Var = zp6Var.X) != null) {
                    n55Var.c.d = 0L;
                    zp6Var.Y.c.d = 0L;
                    zp6Var.e0();
                    return;
                }
                return;
            case 1:
                bm.E2(zp6Var.U);
                return;
            case 2:
                zp6Var.q0();
                return;
            case 3:
                wa1.l0(zp6Var);
                return;
            case 4:
                zp6Var.r0();
                return;
            case 5:
                new fs7(zp6Var, zp6Var.getParentActivity()).show();
                return;
            case 6:
                zp6Var.presentFragment(new wa1(zu2.j("needFinishFragment", false)));
                return;
            case 7:
                zp6Var.i0();
                return;
            case 8:
                zp6Var.j0(false);
                return;
            default:
                if (zp6Var.getParentActivity() != null && (q55VarArr = zp6Var.O) != null) {
                    q55 q55Var = q55VarArr[5];
                    float width = ((q55Var.getWidth() / 2.0f) + (zp6Var.b.getWidth() - ((q55Var.getX() + zp6Var.J.getX()) + q55Var.getWidth()))) / bm.p;
                    vm5 vm5Var = new vm5(zp6Var.getParentActivity(), 3);
                    zp6Var.U = vm5Var;
                    vm5Var.setTranslationY(bm.M(4.0f) + (-zp6Var.P));
                    zp6Var.U.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    zp6Var.U.q(false);
                    zp6Var.U.j(true);
                    zp6Var.U.u(ii6.M0(2131743857, null));
                    zp6Var.U.o(1.0f, (-width) + 7.33f);
                    zp6Var.b.addView(zp6Var.U, j3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    vm5 vm5Var2 = zp6Var.U;
                    vm5Var2.r0 = new up6(zp6Var, (byte) 1);
                    vm5Var2.d = 8000L;
                    vm5Var2.w();
                    xm5.r.b();
                    return;
                }
                return;
        }
    }
}
