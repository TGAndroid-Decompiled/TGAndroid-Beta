package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r48 implements Runnable {
    public final byte a;
    public final b68 b;

    public r48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = b68Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    b68Var.Z[0].requestFocus();
                    ol.F3(b68Var.Z[0]);
                    return;
                }
                return;
            case 1:
                b68Var.presentFragment(b68Var.i1, true);
                b68Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = b68Var.b0;
                if (editTextBoldCursorArr != null) {
                    b68Var.L1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                ol.F3(b68Var.Z[2]);
                return;
            case 4:
                b68Var.A1();
                return;
            case 5:
                break;
            default:
                b68Var.finishFragment();
                return;
        }
        while (i < b68Var.d0.getChildCount()) {
            View childAt = b68Var.d0.getChildAt(i);
            if (childAt instanceof a68) {
                b68Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        b68Var.A1();
        b68Var.r1.clear();
        b68Var.q1.clear();
        b68Var.E.values.clear();
        b68Var.U1();
    }
}
