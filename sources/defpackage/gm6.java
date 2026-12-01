package defpackage;

import android.os.Build;
public final class gm6 implements Runnable {
    public final byte a;
    public final lm6 b;

    public gm6(lm6 lm6Var, byte b) {
        this.a = b;
        this.b = lm6Var;
    }

    @Override
    public final void run() {
        g25 g25Var;
        j25[] j25VarArr;
        byte b = this.a;
        lm6 lm6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (g25Var = lm6Var.X) != null) {
                    g25Var.c.d = 0L;
                    lm6Var.Y.c.d = 0L;
                    lm6Var.d0();
                    return;
                }
                return;
            case 1:
                lm6Var.p0();
                return;
            case 2:
                w91.k0(lm6Var);
                return;
            case 3:
                lm6Var.q0();
                return;
            case 4:
                new ep7(lm6Var, lm6Var.getParentActivity()).show();
                return;
            case 5:
                lm6Var.presentFragment(new w91(et2.l("needFinishFragment", false)));
                return;
            case 6:
                lm6Var.h0();
                return;
            case 7:
                lm6Var.i0(false);
                return;
            case 8:
                if (lm6Var.getParentActivity() != null && (j25VarArr = lm6Var.O) != null) {
                    j25 j25Var = j25VarArr[5];
                    float width = ((j25Var.getWidth() / 2.0f) + (lm6Var.b.getWidth() - ((j25Var.getX() + lm6Var.J.getX()) + j25Var.getWidth()))) / gl.p;
                    kj5 kj5Var = new kj5(lm6Var.getParentActivity(), 3);
                    lm6Var.U = kj5Var;
                    kj5Var.setTranslationY(gl.M(4.0f) + (-lm6Var.P));
                    lm6Var.U.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                    lm6Var.U.q(false);
                    lm6Var.U.j(true);
                    lm6Var.U.u(ue6.M0(2131743944, null));
                    lm6Var.U.o(1.0f, (-width) + 7.33f);
                    lm6Var.b.addView(lm6Var.U, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    kj5 kj5Var2 = lm6Var.U;
                    kj5Var2.r0 = new gm6(lm6Var, (byte) 9);
                    kj5Var2.d = 8000L;
                    kj5Var2.w();
                    mj5.r.b();
                    return;
                }
                return;
            default:
                gl.C2(lm6Var.U);
                return;
        }
    }
}
