package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class qx1 implements Runnable {
    public final byte a;
    public final wx1 b;

    public qx1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void run() {
        hx5 hx5Var;
        hx5 hx5Var2;
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                yx1 yx1Var = wx1Var.B;
                wx1Var.e = new SparseIntArray();
                if (wx1Var.a.isEmpty()) {
                    wx1Var.n = true;
                    wx1Var.n();
                    wx1Var.o();
                }
                fh7 fh7Var = (fh7) yx1Var.getThemedDrawable("drawableMsgOut");
                wx1Var.o = fh7Var;
                hx5Var = ((e) yx1Var).parentLayout;
                fh7Var.J = hx5Var.getMessageDrawableOutStart();
                fh7 fh7Var2 = (fh7) yx1Var.getThemedDrawable("drawableMsgOutMedia");
                wx1Var.p = fh7Var2;
                hx5Var2 = ((e) yx1Var).parentLayout;
                fh7Var2.J = hx5Var2.getMessageDrawableOutMediaStart();
                wx1Var.o.K = 0.0f;
                wx1Var.p.K = 0.0f;
                yx1Var.qd();
                wx1Var.v(0.0f);
                return;
            default:
                wx1Var.o.J = null;
                wx1Var.p.J = null;
                wx1Var.e = null;
                if (wx1Var.n) {
                    wx1Var.n = false;
                    wx1Var.a.clear();
                    wx1Var.b.clear();
                }
                wx1Var.v(1.0f);
                return;
        }
    }
}
