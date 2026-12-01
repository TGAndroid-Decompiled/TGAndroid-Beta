package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class ak3 extends UndoView {
    public final yk3 k0;

    public ak3(yk3 yk3Var, Activity activity) {
        super(activity);
        this.k0 = yk3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            xk3[] xk3VarArr = this.k0.f0;
            if (i < xk3VarArr.length) {
                if (xk3VarArr[i].y.k()) {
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
        yk3 yk3Var = this.k0;
        yk3Var.T4(true, true);
        if (yk3Var.T1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < yk3Var.T1.size()) {
                    if (((TLRPC.Dialog) yk3Var.T1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                yk3Var.f0[0].d.f();
                gl.d3(new li7(this, i2, (TLRPC.Dialog) yk3Var.T1.remove(i2), (byte) 18));
            } else {
                yk3Var.T4(false, true);
            }
        }
        yk3Var.H2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        yk3 yk3Var = this.k0;
        UndoView[] undoViewArr = yk3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                yk3Var.w1 = Math.max(0.0f, (gl.M(8.0f) + getMeasuredHeight()) - f);
                yk3Var.t5();
            }
        }
    }
}
