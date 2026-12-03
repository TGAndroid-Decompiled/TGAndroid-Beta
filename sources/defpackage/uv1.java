package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class uv1 implements Runnable {
    public final byte a;
    public final aw1 b;

    public uv1(aw1 aw1Var, byte b) {
        this.a = b;
        this.b = aw1Var;
    }

    @Override
    public final void run() {
        so5 so5Var;
        so5 so5Var2;
        byte b = this.a;
        aw1 aw1Var = this.b;
        switch (b) {
            case 0:
                aw1Var.e = new SparseIntArray();
                cw1 cw1Var = aw1Var.G;
                t77 t77Var = (t77) cw1Var.getThemedDrawable("drawableMsgOut");
                aw1Var.t = t77Var;
                so5Var = ((e) cw1Var).parentLayout;
                t77Var.J = so5Var.getMessageDrawableOutStart();
                t77 t77Var2 = (t77) cw1Var.getThemedDrawable("drawableMsgOutMedia");
                aw1Var.u = t77Var2;
                so5Var2 = ((e) cw1Var).parentLayout;
                t77Var2.J = so5Var2.getMessageDrawableOutMediaStart();
                aw1Var.t.K = 0.0f;
                aw1Var.u.K = 0.0f;
                cw1Var.cd();
                aw1Var.t(0.0f);
                return;
            default:
                aw1Var.t.J = null;
                aw1Var.u.J = null;
                aw1Var.e = null;
                aw1Var.t(1.0f);
                return;
        }
    }
}
