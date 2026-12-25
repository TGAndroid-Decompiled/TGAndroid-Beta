package defpackage;

import android.view.View;
public final class iq1 implements View.OnLongClickListener {
    public final byte a;
    public final wx1 b;

    public iq1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        qh7 qh7Var;
        qh7 qh7Var2;
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                return wx1Var.U9();
            case 1:
                wx1 wx1Var2 = this.b;
                byte b2 = wx1Var2.vc;
                if (b2 == 1 && (qh7Var2 = wx1Var2.L5) != null) {
                    wx1Var2.l(qh7Var2.i1(), 0, true, 0, true, 0);
                    return true;
                } else if (wx1Var2.B5 == null || b2 != 2 || (qh7Var = wx1Var2.J5) == null) {
                    return false;
                } else {
                    wx1Var2.l(qh7Var.i1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                qh7 qh7Var3 = wx1Var.z5;
                if (qh7Var3 == null) {
                    return false;
                }
                if (!cn.g(qh7Var3.T0)) {
                    return true;
                }
                new b61(n41.a(wx1Var.getParentActivity()), wx1Var.Ma).k(false).j();
                return true;
        }
    }
}
