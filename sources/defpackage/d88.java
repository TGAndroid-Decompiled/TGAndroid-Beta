package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d88 implements Runnable {
    public final byte a;
    public final o98 b;

    public d88(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = o98Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    o98Var.Z[0].requestFocus();
                    bm.H3(o98Var.Z[0]);
                    return;
                }
                return;
            case 1:
                o98Var.presentFragment(o98Var.i1, true);
                o98Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = o98Var.b0;
                if (editTextBoldCursorArr != null) {
                    o98Var.M1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                bm.H3(o98Var.Z[2]);
                return;
            case 4:
                o98Var.B1();
                return;
            case 5:
                break;
            default:
                o98Var.finishFragment();
                return;
        }
        while (i < o98Var.d0.getChildCount()) {
            View childAt = o98Var.d0.getChildAt(i);
            if (childAt instanceof n98) {
                o98Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        o98Var.B1();
        o98Var.r1.clear();
        o98Var.q1.clear();
        o98Var.E.values.clear();
        o98Var.V1();
    }
}
