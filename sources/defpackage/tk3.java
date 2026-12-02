package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class tk3 extends UndoView {
    public final rl3 k0;

    public tk3(rl3 rl3Var, Activity activity) {
        super(activity);
        this.k0 = rl3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            ql3[] ql3VarArr = this.k0.f0;
            if (i < ql3VarArr.length) {
                if (ql3VarArr[i].y.k()) {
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
        rl3 rl3Var = this.k0;
        rl3Var.U4(true, true);
        if (rl3Var.T1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < rl3Var.T1.size()) {
                    if (((TLRPC.Dialog) rl3Var.T1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                rl3Var.f0[0].d.f();
                ol.d3(new fj7(this, i2, (TLRPC.Dialog) rl3Var.T1.remove(i2), (byte) 18));
            } else {
                rl3Var.U4(false, true);
            }
        }
        rl3Var.I2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        rl3 rl3Var = this.k0;
        UndoView[] undoViewArr = rl3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                rl3Var.w1 = Math.max(0.0f, (ol.M(8.0f) + getMeasuredHeight()) - f);
                rl3Var.u5();
            }
        }
    }
}
