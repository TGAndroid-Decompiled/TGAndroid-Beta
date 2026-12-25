package defpackage;

import android.os.Build;
public final class kw6 implements Runnable {
    public final byte a;
    public final pw6 b;

    public kw6(pw6 pw6Var, byte b) {
        this.a = b;
        this.b = pw6Var;
    }

    @Override
    public final void run() {
        jb5 jb5Var;
        mb5[] mb5VarArr;
        byte b = this.a;
        pw6 pw6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (jb5Var = pw6Var.a0) != null) {
                    jb5Var.c.d = 0L;
                    pw6Var.b0.c.d = 0L;
                    pw6Var.k0();
                    return;
                }
                return;
            case 1:
                cn.F2(pw6Var.X);
                return;
            case 2:
                pw6Var.x0();
                return;
            case 3:
                kc1.r0(pw6Var);
                return;
            case 4:
                pw6Var.y0();
                return;
            case 5:
                new hz7(pw6Var, pw6Var.getParentActivity()).show();
                return;
            case 6:
                pw6Var.presentFragment(new kc1(yw2.m("needFinishFragment", false)));
                return;
            case 7:
                pw6Var.o0();
                return;
            case 8:
                pw6Var.p0(false);
                return;
            default:
                if (pw6Var.getParentActivity() != null && (mb5VarArr = pw6Var.R) != null) {
                    mb5 mb5Var = mb5VarArr[5];
                    float width = ((mb5Var.getWidth() / 2.0f) + (pw6Var.b.getWidth() - ((mb5Var.getX() + pw6Var.M.getX()) + mb5Var.getWidth()))) / cn.p;
                    ss5 ss5Var = new ss5(pw6Var.getParentActivity(), 3);
                    pw6Var.X = ss5Var;
                    ss5Var.setTranslationY(cn.M(4.0f) + (-pw6Var.S));
                    pw6Var.X.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
                    pw6Var.X.r(false);
                    pw6Var.X.j(true);
                    pw6Var.X.v(uo6.M0(2131743750, null));
                    pw6Var.X.p(1.0f, (-width) + 7.33f);
                    pw6Var.b.addView(pw6Var.X, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ss5 ss5Var2 = pw6Var.X;
                    ss5Var2.u0 = new kw6(pw6Var, (byte) 1);
                    ss5Var2.d = 8000L;
                    ss5Var2.y();
                    us5.r.b();
                    return;
                }
                return;
        }
    }
}
