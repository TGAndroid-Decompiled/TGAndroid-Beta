package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class ru1 implements Runnable {
    public final byte a;
    public final uu1 b;

    public ru1(uu1 uu1Var, byte b) {
        this.a = b;
        this.b = uu1Var;
    }

    @Override
    public final void run() {
        fo5 fo5Var;
        fo5 fo5Var2;
        byte b = this.a;
        uu1 uu1Var = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = uu1Var.B;
                uu1Var.e = new SparseIntArray();
                if (uu1Var.a.isEmpty()) {
                    uu1Var.n = true;
                    uu1Var.n();
                    uu1Var.o();
                }
                c77 c77Var = (c77) wu1Var.getThemedDrawable("drawableMsgOut");
                uu1Var.o = c77Var;
                fo5Var = ((e) wu1Var).parentLayout;
                c77Var.J = fo5Var.getMessageDrawableOutStart();
                c77 c77Var2 = (c77) wu1Var.getThemedDrawable("drawableMsgOutMedia");
                uu1Var.p = c77Var2;
                fo5Var2 = ((e) wu1Var).parentLayout;
                c77Var2.J = fo5Var2.getMessageDrawableOutMediaStart();
                uu1Var.o.K = 0.0f;
                uu1Var.p.K = 0.0f;
                wu1Var.xd();
                uu1Var.v(0.0f);
                return;
            default:
                uu1Var.o.J = null;
                uu1Var.p.J = null;
                uu1Var.e = null;
                if (uu1Var.n) {
                    uu1Var.n = false;
                    uu1Var.a.clear();
                    uu1Var.b.clear();
                }
                uu1Var.v(1.0f);
                return;
        }
    }
}
