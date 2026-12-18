package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class rw1 implements Runnable {
    public final byte a;
    public final xw1 b;

    public rw1(xw1 xw1Var, byte b) {
        this.a = b;
        this.b = xw1Var;
    }

    @Override
    public final void run() {
        aw5 aw5Var;
        aw5 aw5Var2;
        byte b = this.a;
        xw1 xw1Var = this.b;
        switch (b) {
            case 0:
                xw1Var.e = new SparseIntArray();
                zw1 zw1Var = xw1Var.z;
                sf7 sf7Var = (sf7) zw1Var.getThemedDrawable("drawableMsgOut");
                xw1Var.m = sf7Var;
                aw5Var = ((e) zw1Var).parentLayout;
                sf7Var.J = aw5Var.getMessageDrawableOutStart();
                sf7 sf7Var2 = (sf7) zw1Var.getThemedDrawable("drawableMsgOutMedia");
                xw1Var.n = sf7Var2;
                aw5Var2 = ((e) zw1Var).parentLayout;
                sf7Var2.J = aw5Var2.getMessageDrawableOutMediaStart();
                xw1Var.m.K = 0.0f;
                xw1Var.n.K = 0.0f;
                zw1Var.kd();
                xw1Var.u(0.0f);
                return;
            default:
                xw1Var.m.J = null;
                xw1Var.n.J = null;
                xw1Var.e = null;
                xw1Var.u(1.0f);
                return;
        }
    }
}
