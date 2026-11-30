package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class uu1 implements Runnable {
    public final byte a;
    public final av1 b;

    public uu1(av1 av1Var, byte b) {
        this.a = b;
        this.b = av1Var;
    }

    @Override
    public final void run() {
        zm5 zm5Var;
        zm5 zm5Var2;
        byte b = this.a;
        av1 av1Var = this.b;
        switch (b) {
            case 0:
                av1Var.e = new SparseIntArray();
                cv1 cv1Var = av1Var.G;
                a67 a67Var = (a67) cv1Var.getThemedDrawable("drawableMsgOut");
                av1Var.t = a67Var;
                zm5Var = ((e) cv1Var).parentLayout;
                a67Var.J = zm5Var.getMessageDrawableOutStart();
                a67 a67Var2 = (a67) cv1Var.getThemedDrawable("drawableMsgOutMedia");
                av1Var.u = a67Var2;
                zm5Var2 = ((e) cv1Var).parentLayout;
                a67Var2.J = zm5Var2.getMessageDrawableOutMediaStart();
                av1Var.t.K = 0.0f;
                av1Var.u.K = 0.0f;
                cv1Var.bd();
                av1Var.t(0.0f);
                return;
            default:
                av1Var.t.J = null;
                av1Var.u.J = null;
                av1Var.e = null;
                av1Var.t(1.0f);
                return;
        }
    }
}
