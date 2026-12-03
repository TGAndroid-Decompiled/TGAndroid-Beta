package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q48 implements Runnable {
    public final byte a;
    public final a68 b;

    public q48(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = a68Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    a68Var.Z[0].requestFocus();
                    ol.F3(a68Var.Z[0]);
                    return;
                }
                return;
            case 1:
                a68Var.presentFragment(a68Var.i1, true);
                a68Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = a68Var.b0;
                if (editTextBoldCursorArr != null) {
                    a68Var.L1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                ol.F3(a68Var.Z[2]);
                return;
            case 4:
                a68Var.A1();
                return;
            case 5:
                break;
            default:
                a68Var.finishFragment();
                return;
        }
        while (i < a68Var.d0.getChildCount()) {
            View childAt = a68Var.d0.getChildAt(i);
            if (childAt instanceof z58) {
                a68Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        a68Var.A1();
        a68Var.r1.clear();
        a68Var.q1.clear();
        a68Var.E.values.clear();
        a68Var.U1();
    }
}
