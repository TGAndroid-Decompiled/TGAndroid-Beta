package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n78 implements Runnable {
    public final byte a;
    public final w88 b;

    public n78(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = w88Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    w88Var.Z[0].requestFocus();
                    bm.H3(w88Var.Z[0]);
                    return;
                }
                return;
            case 1:
                w88Var.presentFragment(w88Var.i1, true);
                w88Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = w88Var.b0;
                if (editTextBoldCursorArr != null) {
                    w88Var.L1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                bm.H3(w88Var.Z[2]);
                return;
            case 4:
                w88Var.A1();
                return;
            case 5:
                break;
            default:
                w88Var.finishFragment();
                return;
        }
        while (i < w88Var.d0.getChildCount()) {
            View childAt = w88Var.d0.getChildAt(i);
            if (childAt instanceof v88) {
                w88Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        w88Var.A1();
        w88Var.r1.clear();
        w88Var.q1.clear();
        w88Var.E.values.clear();
        w88Var.U1();
    }
}
