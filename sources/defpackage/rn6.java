package defpackage;

import android.os.Build;
public final class rn6 implements Runnable {
    public final byte a;
    public final wn6 b;

    public rn6(wn6 wn6Var, byte b) {
        this.a = b;
        this.b = wn6Var;
    }

    @Override
    public final void run() {
        q35 q35Var;
        t35[] t35VarArr;
        byte b = this.a;
        wn6 wn6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (q35Var = wn6Var.X) != null) {
                    q35Var.c.d = 0L;
                    wn6Var.Y.c.d = 0L;
                    wn6Var.d0();
                    return;
                }
                return;
            case 1:
                ul.D2(wn6Var.U);
                return;
            case 2:
                wn6Var.p0();
                return;
            case 3:
                oa1.k0(wn6Var);
                return;
            case 4:
                wn6Var.q0();
                return;
            case 5:
                new kq7(wn6Var, wn6Var.getParentActivity()).show();
                return;
            case 6:
                wn6Var.presentFragment(new oa1(gu2.k("needFinishFragment", false)));
                return;
            case 7:
                wn6Var.h0();
                return;
            case 8:
                wn6Var.i0(false);
                return;
            default:
                if (wn6Var.getParentActivity() != null && (t35VarArr = wn6Var.O) != null) {
                    t35 t35Var = t35VarArr[5];
                    float width = ((t35Var.getWidth() / 2.0f) + (wn6Var.b.getWidth() - ((t35Var.getX() + wn6Var.J.getX()) + t35Var.getWidth()))) / ul.p;
                    uk5 uk5Var = new uk5(wn6Var.getParentActivity(), 3);
                    wn6Var.U = uk5Var;
                    uk5Var.setTranslationY(ul.M(4.0f) + (-wn6Var.P));
                    wn6Var.U.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
                    wn6Var.U.q(false);
                    wn6Var.U.j(true);
                    wn6Var.U.u(fg6.M0(2131743896, null));
                    wn6Var.U.o(1.0f, (-width) + 7.33f);
                    wn6Var.b.addView(wn6Var.U, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    uk5 uk5Var2 = wn6Var.U;
                    uk5Var2.r0 = new rn6(wn6Var, (byte) 1);
                    uk5Var2.d = 8000L;
                    uk5Var2.w();
                    wk5.r.b();
                    return;
                }
                return;
        }
    }
}
