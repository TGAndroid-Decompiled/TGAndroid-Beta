package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class rv1 implements Runnable {
    public final byte a;
    public final xv1 b;

    public rv1(xv1 xv1Var, byte b) {
        this.a = b;
        this.b = xv1Var;
    }

    @Override
    public final void run() {
        qm5 qm5Var;
        qm5 qm5Var2;
        byte b = this.a;
        xv1 xv1Var = this.b;
        switch (b) {
            case 0:
                xv1Var.e = new SparseIntArray();
                zv1 zv1Var = xv1Var.G;
                s57 s57Var = (s57) zv1Var.getThemedDrawable("drawableMsgOut");
                xv1Var.t = s57Var;
                qm5Var = ((e) zv1Var).parentLayout;
                s57Var.J = qm5Var.getMessageDrawableOutStart();
                s57 s57Var2 = (s57) zv1Var.getThemedDrawable("drawableMsgOutMedia");
                xv1Var.u = s57Var2;
                qm5Var2 = ((e) zv1Var).parentLayout;
                s57Var2.J = qm5Var2.getMessageDrawableOutMediaStart();
                xv1Var.t.K = 0.0f;
                xv1Var.u.K = 0.0f;
                zv1Var.dd();
                xv1Var.t(0.0f);
                return;
            default:
                xv1Var.t.J = null;
                xv1Var.u.J = null;
                xv1Var.e = null;
                xv1Var.t(1.0f);
                return;
        }
    }
}
