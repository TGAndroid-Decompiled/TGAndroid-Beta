package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class ck3 extends UndoView {
    public final bl3 k0;

    public ck3(bl3 bl3Var, Activity activity) {
        super(activity);
        this.k0 = bl3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            al3[] al3VarArr = this.k0.f0;
            if (i < al3VarArr.length) {
                if (al3VarArr[i].y.k()) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    @Override
    public final void g(int i, long j) {
        if (i != 1 && i != 27) {
            return;
        }
        bl3 bl3Var = this.k0;
        bl3Var.U4(true, true);
        if (bl3Var.T1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < bl3Var.T1.size()) {
                    if (((TLRPC.Dialog) bl3Var.T1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                bl3Var.f0[0].d.f();
                hm.c3(new eh7(this, i2, (TLRPC.Dialog) bl3Var.T1.remove(i2), (byte) 18));
            } else {
                bl3Var.U4(false, true);
            }
        }
        bl3Var.I2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        bl3 bl3Var = this.k0;
        UndoView[] undoViewArr = bl3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                bl3Var.w1 = Math.max(0.0f, (hm.L(8.0f) + getMeasuredHeight()) - f);
                bl3Var.u5();
            }
        }
    }
}
