package defpackage;

import android.os.Build;
public final class hm6 implements Runnable {
    public final byte a;
    public final mm6 b;

    public hm6(mm6 mm6Var, byte b) {
        this.a = b;
        this.b = mm6Var;
    }

    @Override
    public final void run() {
        h25 h25Var;
        k25[] k25VarArr;
        byte b = this.a;
        mm6 mm6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (h25Var = mm6Var.X) != null) {
                    h25Var.c.d = 0L;
                    mm6Var.Y.c.d = 0L;
                    mm6Var.c0();
                    return;
                }
                return;
            case 1:
                mm6Var.o0();
                return;
            case 2:
                w91.j0(mm6Var);
                return;
            case 3:
                mm6Var.p0();
                return;
            case 4:
                new ep7(mm6Var, mm6Var.getParentActivity()).show();
                return;
            case 5:
                mm6Var.presentFragment(new w91(et2.l("needFinishFragment", false)));
                return;
            case 6:
                mm6Var.g0();
                return;
            case 7:
                mm6Var.h0(false);
                return;
            case 8:
                if (mm6Var.getParentActivity() != null && (k25VarArr = mm6Var.O) != null) {
                    k25 k25Var = k25VarArr[5];
                    float width = ((k25Var.getWidth() / 2.0f) + (mm6Var.b.getWidth() - ((k25Var.getX() + mm6Var.J.getX()) + k25Var.getWidth()))) / gl.p;
                    lj5 lj5Var = new lj5(mm6Var.getParentActivity(), 3);
                    mm6Var.U = lj5Var;
                    lj5Var.setTranslationY(gl.M(4.0f) + (-mm6Var.P));
                    mm6Var.U.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                    mm6Var.U.q(false);
                    mm6Var.U.j(true);
                    mm6Var.U.u(ve6.M0(2131743946, null));
                    mm6Var.U.o(1.0f, (-width) + 7.33f);
                    mm6Var.b.addView(mm6Var.U, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    lj5 lj5Var2 = mm6Var.U;
                    lj5Var2.r0 = new hm6(mm6Var, (byte) 9);
                    lj5Var2.d = 8000L;
                    lj5Var2.w();
                    nj5.r.b();
                    return;
                }
                return;
            default:
                gl.C2(mm6Var.U);
                return;
        }
    }
}
