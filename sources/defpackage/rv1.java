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
        tr5 tr5Var;
        tr5 tr5Var2;
        byte b = this.a;
        xv1 xv1Var = this.b;
        switch (b) {
            case 0:
                xv1Var.e = new SparseIntArray();
                zv1 zv1Var = xv1Var.z;
                eb7 eb7Var = (eb7) zv1Var.getThemedDrawable("drawableMsgOut");
                xv1Var.m = eb7Var;
                tr5Var = ((e) zv1Var).parentLayout;
                eb7Var.J = tr5Var.getMessageDrawableOutStart();
                eb7 eb7Var2 = (eb7) zv1Var.getThemedDrawable("drawableMsgOutMedia");
                xv1Var.n = eb7Var2;
                tr5Var2 = ((e) zv1Var).parentLayout;
                eb7Var2.J = tr5Var2.getMessageDrawableOutMediaStart();
                xv1Var.m.K = 0.0f;
                xv1Var.n.K = 0.0f;
                zv1Var.hd();
                xv1Var.t(0.0f);
                return;
            default:
                xv1Var.m.J = null;
                xv1Var.n.J = null;
                xv1Var.e = null;
                xv1Var.t(1.0f);
                return;
        }
    }
}
