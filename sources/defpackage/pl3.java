package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class pl3 extends UndoView {
    public final om3 k0;

    public pl3(om3 om3Var, Activity activity) {
        super(activity);
        this.k0 = om3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            nm3[] nm3VarArr = this.k0.f0;
            if (i < nm3VarArr.length) {
                if (nm3VarArr[i].y.k()) {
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
        om3 om3Var = this.k0;
        om3Var.V4(true, true);
        if (om3Var.T1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < om3Var.T1.size()) {
                    if (((TLRPC.Dialog) om3Var.T1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                om3Var.f0[0].d.f();
                bm.g3(new um7(this, i2, (TLRPC.Dialog) om3Var.T1.remove(i2), (byte) 18));
            } else {
                om3Var.V4(false, true);
            }
        }
        om3Var.I2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        om3 om3Var = this.k0;
        UndoView[] undoViewArr = om3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                om3Var.w1 = Math.max(0.0f, (bm.M(8.0f) + getMeasuredHeight()) - f);
                om3Var.v5();
            }
        }
    }
}
