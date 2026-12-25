package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class ox1 implements Runnable {
    public final byte a;
    public final ux1 b;

    public ox1(ux1 ux1Var, byte b) {
        this.a = b;
        this.b = ux1Var;
    }

    @Override
    public final void run() {
        dx5 dx5Var;
        dx5 dx5Var2;
        byte b = this.a;
        ux1 ux1Var = this.b;
        switch (b) {
            case 0:
                wx1 wx1Var = ux1Var.B;
                ux1Var.e = new SparseIntArray();
                if (ux1Var.a.isEmpty()) {
                    ux1Var.n = true;
                    ux1Var.n();
                    ux1Var.o();
                }
                qg7 qg7Var = (qg7) wx1Var.getThemedDrawable("drawableMsgOut");
                ux1Var.o = qg7Var;
                dx5Var = ((e) wx1Var).parentLayout;
                qg7Var.J = dx5Var.getMessageDrawableOutStart();
                qg7 qg7Var2 = (qg7) wx1Var.getThemedDrawable("drawableMsgOutMedia");
                ux1Var.p = qg7Var2;
                dx5Var2 = ((e) wx1Var).parentLayout;
                qg7Var2.J = dx5Var2.getMessageDrawableOutMediaStart();
                ux1Var.o.K = 0.0f;
                ux1Var.p.K = 0.0f;
                wx1Var.rd();
                ux1Var.v(0.0f);
                return;
            default:
                ux1Var.o.J = null;
                ux1Var.p.J = null;
                ux1Var.e = null;
                if (ux1Var.n) {
                    ux1Var.n = false;
                    ux1Var.a.clear();
                    ux1Var.b.clear();
                }
                ux1Var.v(1.0f);
                return;
        }
    }
}
