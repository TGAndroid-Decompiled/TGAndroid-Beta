package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hg8 implements Runnable {
    public final byte a;
    public final rh8 b;

    public hg8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = rh8Var.d0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    rh8Var.c0[0].requestFocus();
                    an.J3(rh8Var.c0[0]);
                    return;
                }
                return;
            case 1:
                rh8Var.presentFragment(rh8Var.l1, true);
                rh8Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = rh8Var.e0;
                if (editTextBoldCursorArr != null) {
                    rh8Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                an.J3(rh8Var.c0[2]);
                return;
            case 4:
                break;
            case 5:
                rh8Var.I1();
                return;
            default:
                rh8Var.finishFragment();
                return;
        }
        while (i < rh8Var.g0.getChildCount()) {
            View childAt = rh8Var.g0.getChildAt(i);
            if (childAt instanceof qh8) {
                rh8Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        rh8Var.I1();
        rh8Var.u1.clear();
        rh8Var.t1.clear();
        rh8Var.H.values.clear();
        rh8Var.c2();
    }
}
