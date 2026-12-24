package defpackage;

import android.os.Build;
public final class lq6 implements Runnable {
    public final byte a;
    public final qq6 b;

    public lq6(qq6 qq6Var, byte b) {
        this.a = b;
        this.b = qq6Var;
    }

    @Override
    public final void run() {
        y55 y55Var;
        b65[] b65VarArr;
        byte b = this.a;
        qq6 qq6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (y55Var = qq6Var.X) != null) {
                    y55Var.c.d = 0L;
                    qq6Var.Y.c.d = 0L;
                    qq6Var.d0();
                    return;
                }
                return;
            case 1:
                bm.F2(qq6Var.U);
                return;
            case 2:
                qq6Var.q0();
                return;
            case 3:
                ta1.k0(qq6Var);
                return;
            case 4:
                qq6Var.r0();
                return;
            case 5:
                new jt7(qq6Var, qq6Var.getParentActivity()).show();
                return;
            case 6:
                qq6Var.presentFragment(new ta1(xu2.j("needFinishFragment", false)));
                return;
            case 7:
                qq6Var.h0();
                return;
            case 8:
                qq6Var.i0(false);
                return;
            default:
                if (qq6Var.getParentActivity() != null && (b65VarArr = qq6Var.O) != null) {
                    b65 b65Var = b65VarArr[5];
                    float width = ((b65Var.getWidth() / 2.0f) + (qq6Var.b.getWidth() - ((b65Var.getX() + qq6Var.J.getX()) + b65Var.getWidth()))) / bm.p;
                    in5 in5Var = new in5(qq6Var.getParentActivity(), 3);
                    qq6Var.U = in5Var;
                    in5Var.setTranslationY(bm.M(4.0f) + (-qq6Var.P));
                    qq6Var.U.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    qq6Var.U.q(false);
                    qq6Var.U.j(true);
                    qq6Var.U.u(wi6.M0(2131743778, null));
                    qq6Var.U.o(1.0f, (-width) + 7.33f);
                    qq6Var.b.addView(qq6Var.U, o6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    in5 in5Var2 = qq6Var.U;
                    in5Var2.r0 = new lq6(qq6Var, (byte) 1);
                    in5Var2.d = 8000L;
                    in5Var2.x();
                    kn5.r.b();
                    return;
                }
                return;
        }
    }
}
