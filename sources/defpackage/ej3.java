package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class ej3 extends UndoView {
    public final dk3 k0;

    public ej3(dk3 dk3Var, Activity activity) {
        super(activity);
        this.k0 = dk3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            ck3[] ck3VarArr = this.k0.f0;
            if (i < ck3VarArr.length) {
                if (ck3VarArr[i].y.k()) {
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
        dk3 dk3Var = this.k0;
        dk3Var.T4(true, true);
        if (dk3Var.T1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < dk3Var.T1.size()) {
                    if (((TLRPC.Dialog) dk3Var.T1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                dk3Var.f0[0].d.f();
                gl.d3(new ig7(this, i2, (TLRPC.Dialog) dk3Var.T1.remove(i2), (byte) 18));
            } else {
                dk3Var.T4(false, true);
            }
        }
        dk3Var.H2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        dk3 dk3Var = this.k0;
        UndoView[] undoViewArr = dk3Var.z0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                dk3Var.w1 = Math.max(0.0f, (gl.M(8.0f) + getMeasuredHeight()) - f);
                dk3Var.t5();
            }
        }
    }
}
