package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class hj3 extends UndoView {
    public final gk3 k0;

    public hj3(gk3 gk3Var, Activity activity) {
        super(activity);
        this.k0 = gk3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            fk3[] fk3VarArr = this.k0.f0;
            if (i < fk3VarArr.length) {
                if (fk3VarArr[i].y.k()) {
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
        gk3 gk3Var = this.k0;
        gk3Var.T4(true, true);
        if (gk3Var.T1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < gk3Var.T1.size()) {
                    if (((TLRPC.Dialog) gk3Var.T1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                gk3Var.f0[0].d.f();
                hl.d3(new lh7(this, i2, (TLRPC.Dialog) gk3Var.T1.remove(i2), (byte) 18));
            } else {
                gk3Var.T4(false, true);
            }
        }
        gk3Var.H2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        gk3 gk3Var = this.k0;
        UndoView[] undoViewArr = gk3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                gk3Var.w1 = Math.max(0.0f, (hl.M(8.0f) + getMeasuredHeight()) - f);
                gk3Var.t5();
            }
        }
    }
}
