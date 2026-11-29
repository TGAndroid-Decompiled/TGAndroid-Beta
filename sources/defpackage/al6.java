package defpackage;

import android.os.Build;
public final class al6 implements Runnable {
    public final byte a;
    public final fl6 b;

    public al6(fl6 fl6Var, byte b) {
        this.a = b;
        this.b = fl6Var;
    }

    @Override
    public final void run() {
        k15 k15Var;
        n15[] n15VarArr;
        byte b = this.a;
        fl6 fl6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (k15Var = fl6Var.V) != null) {
                    k15Var.c.d = 0L;
                    fl6Var.W.c.d = 0L;
                    fl6Var.d0();
                    return;
                }
                return;
            case 1:
                fl6Var.p0();
                return;
            case 2:
                ka1.k0(fl6Var);
                return;
            case 3:
                fl6Var.q0();
                return;
            case 4:
                new xn7(fl6Var, fl6Var.getParentActivity()).show();
                return;
            case 5:
                fl6Var.presentFragment(new ka1(ht2.l("needFinishFragment", false)));
                return;
            case 6:
                fl6Var.i0(false);
                return;
            case 7:
                if (fl6Var.getParentActivity() != null && (n15VarArr = fl6Var.N) != null) {
                    n15 n15Var = n15VarArr[5];
                    float width = ((n15Var.getWidth() / 2.0f) + (fl6Var.b.getWidth() - ((n15Var.getX() + fl6Var.I.getX()) + n15Var.getWidth()))) / hm.p;
                    ei5 ei5Var = new ei5(fl6Var.getParentActivity(), 3);
                    fl6Var.S = ei5Var;
                    ei5Var.setTranslationY(hm.L(4.0f) + (-fl6Var.O));
                    fl6Var.S.setPadding(hm.L(7.33f), 0, hm.L(7.33f), 0);
                    fl6Var.S.q(false);
                    fl6Var.S.j(true);
                    fl6Var.S.u(nd6.M0(2131743922, null));
                    fl6Var.S.o(1.0f, (-width) + 7.33f);
                    fl6Var.b.addView(fl6Var.S, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ei5 ei5Var2 = fl6Var.S;
                    ei5Var2.r0 = new al6(fl6Var, (byte) 8);
                    ei5Var2.d = 8000L;
                    ei5Var2.w();
                    gi5.r.b();
                    return;
                }
                return;
            default:
                hm.B2(fl6Var.S);
                return;
        }
    }
}
