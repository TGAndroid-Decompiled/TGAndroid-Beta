package defpackage;

import android.os.Build;
public final class an6 implements Runnable {
    public final byte a;
    public final fn6 b;

    public an6(fn6 fn6Var, byte b) {
        this.a = b;
        this.b = fn6Var;
    }

    @Override
    public final void run() {
        b35 b35Var;
        e35[] e35VarArr;
        byte b = this.a;
        fn6 fn6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (b35Var = fn6Var.X) != null) {
                    b35Var.c.d = 0L;
                    fn6Var.Y.c.d = 0L;
                    fn6Var.d0();
                    return;
                }
                return;
            case 1:
                fn6Var.p0();
                return;
            case 2:
                ia1.k0(fn6Var);
                return;
            case 3:
                fn6Var.q0();
                return;
            case 4:
                new up7(fn6Var, fn6Var.getParentActivity()).show();
                return;
            case 5:
                fn6Var.presentFragment(new ia1(wt2.l("needFinishFragment", false)));
                return;
            case 6:
                fn6Var.h0();
                return;
            case 7:
                fn6Var.i0(false);
                return;
            case 8:
                if (fn6Var.getParentActivity() != null && (e35VarArr = fn6Var.O) != null) {
                    e35 e35Var = e35VarArr[5];
                    float width = ((e35Var.getWidth() / 2.0f) + (fn6Var.b.getWidth() - ((e35Var.getX() + fn6Var.J.getX()) + e35Var.getWidth()))) / ol.p;
                    fk5 fk5Var = new fk5(fn6Var.getParentActivity(), 3);
                    fn6Var.U = fk5Var;
                    fk5Var.setTranslationY(ol.M(4.0f) + (-fn6Var.P));
                    fn6Var.U.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
                    fn6Var.U.q(false);
                    fn6Var.U.j(true);
                    fn6Var.U.u(pf6.M0(2131743940, null));
                    fn6Var.U.o(1.0f, (-width) + 7.33f);
                    fn6Var.b.addView(fn6Var.U, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    fk5 fk5Var2 = fn6Var.U;
                    fk5Var2.r0 = new an6(fn6Var, (byte) 9);
                    fk5Var2.d = 8000L;
                    fk5Var2.w();
                    hk5.r.b();
                    return;
                }
                return;
            default:
                ol.C2(fn6Var.U);
                return;
        }
    }
}
