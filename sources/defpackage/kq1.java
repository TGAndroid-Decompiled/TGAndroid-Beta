package defpackage;

import android.view.View;
public final class kq1 implements View.OnLongClickListener {
    public final byte a;
    public final yx1 b;

    public kq1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        fi7 fi7Var;
        fi7 fi7Var2;
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                return yx1Var.T9();
            case 1:
                yx1 yx1Var2 = this.b;
                byte b2 = yx1Var2.vc;
                if (b2 == 1 && (fi7Var2 = yx1Var2.L5) != null) {
                    yx1Var2.l(fi7Var2.i1(), 0, true, 0, true, 0);
                    return true;
                } else if (yx1Var2.B5 == null || b2 != 2 || (fi7Var = yx1Var2.J5) == null) {
                    return false;
                } else {
                    yx1Var2.l(fi7Var.i1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                fi7 fi7Var3 = yx1Var.z5;
                if (fi7Var3 == null) {
                    return false;
                }
                if (!cn.g(fi7Var3.T0)) {
                    return true;
                }
                new d61(p41.a(yx1Var.getParentActivity()), yx1Var.Ma).k(false).j();
                return true;
        }
    }
}
