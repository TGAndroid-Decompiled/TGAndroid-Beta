package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j88 implements Runnable {
    public final byte a;
    public final u98 b;

    public j88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = u98Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    u98Var.Z[0].requestFocus();
                    bm.H3(u98Var.Z[0]);
                    return;
                }
                return;
            case 1:
                u98Var.presentFragment(u98Var.i1, true);
                u98Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = u98Var.b0;
                if (editTextBoldCursorArr != null) {
                    u98Var.M1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                bm.H3(u98Var.Z[2]);
                return;
            case 4:
                u98Var.B1();
                return;
            case 5:
                break;
            default:
                u98Var.finishFragment();
                return;
        }
        while (i < u98Var.d0.getChildCount()) {
            View childAt = u98Var.d0.getChildAt(i);
            if (childAt instanceof t98) {
                u98Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        u98Var.B1();
        u98Var.r1.clear();
        u98Var.q1.clear();
        u98Var.E.values.clear();
        u98Var.V1();
    }
}
