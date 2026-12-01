package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b48 implements Runnable {
    public final byte a;
    public final l58 b;

    public b48(l58 l58Var, byte b) {
        this.a = b;
        this.b = l58Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        l58 l58Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = l58Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    l58Var.Z[0].requestFocus();
                    gl.F3(l58Var.Z[0]);
                    return;
                }
                return;
            case 1:
                l58Var.presentFragment(l58Var.i1, true);
                l58Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = l58Var.b0;
                if (editTextBoldCursorArr != null) {
                    l58Var.L1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                gl.F3(l58Var.Z[2]);
                return;
            case 4:
                l58Var.A1();
                return;
            case 5:
                break;
            default:
                l58Var.finishFragment();
                return;
        }
        while (i < l58Var.d0.getChildCount()) {
            View childAt = l58Var.d0.getChildAt(i);
            if (childAt instanceof k58) {
                l58Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        l58Var.A1();
        l58Var.r1.clear();
        l58Var.q1.clear();
        l58Var.E.values.clear();
        l58Var.U1();
    }
}
