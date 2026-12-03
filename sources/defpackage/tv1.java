package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class tv1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public tv1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        qo5 qo5Var;
        qo5 qo5Var2;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.e = new SparseIntArray();
                bw1 bw1Var = zv1Var.G;
                r77 r77Var = (r77) bw1Var.getThemedDrawable("drawableMsgOut");
                zv1Var.t = r77Var;
                qo5Var = ((e) bw1Var).parentLayout;
                r77Var.J = qo5Var.getMessageDrawableOutStart();
                r77 r77Var2 = (r77) bw1Var.getThemedDrawable("drawableMsgOutMedia");
                zv1Var.u = r77Var2;
                qo5Var2 = ((e) bw1Var).parentLayout;
                r77Var2.J = qo5Var2.getMessageDrawableOutMediaStart();
                zv1Var.t.K = 0.0f;
                zv1Var.u.K = 0.0f;
                bw1Var.cd();
                zv1Var.t(0.0f);
                return;
            default:
                zv1Var.t.J = null;
                zv1Var.u.J = null;
                zv1Var.e = null;
                zv1Var.t(1.0f);
                return;
        }
    }
}
