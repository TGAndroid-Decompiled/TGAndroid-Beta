package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g88 implements Runnable {
    public final byte a;
    public final r98 b;

    public g88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = r98Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    r98Var.Z[0].requestFocus();
                    bm.H3(r98Var.Z[0]);
                    return;
                }
                return;
            case 1:
                r98Var.presentFragment(r98Var.i1, true);
                r98Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = r98Var.b0;
                if (editTextBoldCursorArr != null) {
                    r98Var.M1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                bm.H3(r98Var.Z[2]);
                return;
            case 4:
                r98Var.B1();
                return;
            case 5:
                break;
            default:
                r98Var.finishFragment();
                return;
        }
        while (i < r98Var.d0.getChildCount()) {
            View childAt = r98Var.d0.getChildAt(i);
            if (childAt instanceof q98) {
                r98Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        r98Var.B1();
        r98Var.r1.clear();
        r98Var.q1.clear();
        r98Var.E.values.clear();
        r98Var.V1();
    }
}
