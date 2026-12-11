package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class cl3 extends UndoView {
    public final am3 k0;

    public cl3(am3 am3Var, Activity activity) {
        super(activity);
        this.k0 = am3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            zl3[] zl3VarArr = this.k0.f0;
            if (i < zl3VarArr.length) {
                if (zl3VarArr[i].y.k()) {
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
        am3 am3Var = this.k0;
        am3Var.V4(true, true);
        if (am3Var.T1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < am3Var.T1.size()) {
                    if (((TLRPC.Dialog) am3Var.T1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                am3Var.f0[0].d.f();
                am.f3(new pk7(this, i2, (TLRPC.Dialog) am3Var.T1.remove(i2), (byte) 18));
            } else {
                am3Var.V4(false, true);
            }
        }
        am3Var.I2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        am3 am3Var = this.k0;
        UndoView[] undoViewArr = am3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                am3Var.w1 = Math.max(0.0f, (am.M(8.0f) + getMeasuredHeight()) - f);
                am3Var.v5();
            }
        }
    }
}
