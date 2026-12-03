package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class uk3 extends UndoView {
    public final sl3 k0;

    public uk3(sl3 sl3Var, Activity activity) {
        super(activity);
        this.k0 = sl3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            rl3[] rl3VarArr = this.k0.f0;
            if (i < rl3VarArr.length) {
                if (rl3VarArr[i].y.k()) {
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
        sl3 sl3Var = this.k0;
        sl3Var.U4(true, true);
        if (sl3Var.T1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < sl3Var.T1.size()) {
                    if (((TLRPC.Dialog) sl3Var.T1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                sl3Var.f0[0].d.f();
                pl.e3(new fj7(this, i2, (TLRPC.Dialog) sl3Var.T1.remove(i2), (byte) 18));
            } else {
                sl3Var.U4(false, true);
            }
        }
        sl3Var.I2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        sl3 sl3Var = this.k0;
        UndoView[] undoViewArr = sl3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                sl3Var.w1 = Math.max(0.0f, (pl.M(8.0f) + getMeasuredHeight()) - f);
                sl3Var.u5();
            }
        }
    }
}
