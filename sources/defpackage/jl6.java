package defpackage;

import android.os.Build;
public final class jl6 implements Runnable {
    public final byte a;
    public final ol6 b;

    public jl6(ol6 ol6Var, byte b) {
        this.a = b;
        this.b = ol6Var;
    }

    @Override
    public final void run() {
        j15 j15Var;
        m15[] m15VarArr;
        byte b = this.a;
        ol6 ol6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (j15Var = ol6Var.X) != null) {
                    j15Var.c.d = 0L;
                    ol6Var.Y.c.d = 0L;
                    ol6Var.c0();
                    return;
                }
                return;
            case 1:
                ol6Var.o0();
                return;
            case 2:
                k91.j0(ol6Var);
                return;
            case 3:
                ol6Var.p0();
                return;
            case 4:
                new eo7(ol6Var, ol6Var.getParentActivity()).show();
                return;
            case 5:
                ol6Var.presentFragment(new k91(ls2.l("needFinishFragment", false)));
                return;
            case 6:
                ol6Var.g0();
                return;
            case 7:
                ol6Var.h0(false);
                return;
            case 8:
                if (ol6Var.getParentActivity() != null && (m15VarArr = ol6Var.O) != null) {
                    m15 m15Var = m15VarArr[5];
                    float width = ((m15Var.getWidth() / 2.0f) + (ol6Var.b.getWidth() - ((m15Var.getX() + ol6Var.J.getX()) + m15Var.getWidth()))) / hl.p;
                    ni5 ni5Var = new ni5(ol6Var.getParentActivity(), 3);
                    ol6Var.U = ni5Var;
                    ni5Var.setTranslationY(hl.M(4.0f) + (-ol6Var.P));
                    ol6Var.U.setPadding(hl.M(7.33f), 0, hl.M(7.33f), 0);
                    ol6Var.U.q(false);
                    ol6Var.U.j(true);
                    ol6Var.U.u(xd6.M0(2131743946, null));
                    ol6Var.U.o(1.0f, (-width) + 7.33f);
                    ol6Var.b.addView(ol6Var.U, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ni5 ni5Var2 = ol6Var.U;
                    ni5Var2.r0 = new jl6(ol6Var, (byte) 9);
                    ni5Var2.d = 8000L;
                    ni5Var2.w();
                    pi5.r.b();
                    return;
                }
                return;
            default:
                hl.C2(ol6Var.U);
                return;
        }
    }
}
