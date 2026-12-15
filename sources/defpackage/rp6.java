package defpackage;

import android.os.Build;
public final class rp6 implements Runnable {
    public final byte a;
    public final wp6 b;

    public rp6(wp6 wp6Var, byte b) {
        this.a = b;
        this.b = wp6Var;
    }

    @Override
    public final void run() {
        k55 k55Var;
        n55[] n55VarArr;
        byte b = this.a;
        wp6 wp6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (k55Var = wp6Var.X) != null) {
                    k55Var.c.d = 0L;
                    wp6Var.Y.c.d = 0L;
                    wp6Var.e0();
                    return;
                }
                return;
            case 1:
                bm.E2(wp6Var.U);
                return;
            case 2:
                wp6Var.q0();
                return;
            case 3:
                wa1.l0(wp6Var);
                return;
            case 4:
                wp6Var.r0();
                return;
            case 5:
                new bs7(wp6Var, wp6Var.getParentActivity()).show();
                return;
            case 6:
                wp6Var.presentFragment(new wa1(zu2.j("needFinishFragment", false)));
                return;
            case 7:
                wp6Var.i0();
                return;
            case 8:
                wp6Var.j0(false);
                return;
            default:
                if (wp6Var.getParentActivity() != null && (n55VarArr = wp6Var.O) != null) {
                    n55 n55Var = n55VarArr[5];
                    float width = ((n55Var.getWidth() / 2.0f) + (wp6Var.b.getWidth() - ((n55Var.getX() + wp6Var.J.getX()) + n55Var.getWidth()))) / bm.p;
                    sm5 sm5Var = new sm5(wp6Var.getParentActivity(), 3);
                    wp6Var.U = sm5Var;
                    sm5Var.setTranslationY(bm.M(4.0f) + (-wp6Var.P));
                    wp6Var.U.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    wp6Var.U.q(false);
                    wp6Var.U.j(true);
                    wp6Var.U.u(fi6.M0(2131743857, null));
                    wp6Var.U.o(1.0f, (-width) + 7.33f);
                    wp6Var.b.addView(wp6Var.U, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    sm5 sm5Var2 = wp6Var.U;
                    sm5Var2.r0 = new rp6(wp6Var, (byte) 1);
                    sm5Var2.d = 8000L;
                    sm5Var2.w();
                    um5.r.b();
                    return;
                }
                return;
        }
    }
}
