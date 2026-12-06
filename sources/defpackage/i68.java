package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i68 implements Runnable {
    public final byte a;
    public final r78 b;

    public i68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = r78Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    r78Var.Z[0].requestFocus();
                    ul.G3(r78Var.Z[0]);
                    return;
                }
                return;
            case 1:
                r78Var.presentFragment(r78Var.i1, true);
                r78Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = r78Var.b0;
                if (editTextBoldCursorArr != null) {
                    r78Var.L1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                ul.G3(r78Var.Z[2]);
                return;
            case 4:
                r78Var.A1();
                return;
            case 5:
                break;
            default:
                r78Var.finishFragment();
                return;
        }
        while (i < r78Var.d0.getChildCount()) {
            View childAt = r78Var.d0.getChildAt(i);
            if (childAt instanceof q78) {
                r78Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        r78Var.A1();
        r78Var.r1.clear();
        r78Var.q1.clear();
        r78Var.E.values.clear();
        r78Var.U1();
    }
}
