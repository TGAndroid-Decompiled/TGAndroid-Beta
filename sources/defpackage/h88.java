package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h88 implements Runnable {
    public final byte a;
    public final s98 b;

    public h88(s98 s98Var, byte b) {
        this.a = b;
        this.b = s98Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        s98 s98Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = s98Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    s98Var.Z[0].requestFocus();
                    bm.H3(s98Var.Z[0]);
                    return;
                }
                return;
            case 1:
                s98Var.presentFragment(s98Var.i1, true);
                s98Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = s98Var.b0;
                if (editTextBoldCursorArr != null) {
                    s98Var.M1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                bm.H3(s98Var.Z[2]);
                return;
            case 4:
                s98Var.B1();
                return;
            case 5:
                break;
            default:
                s98Var.finishFragment();
                return;
        }
        while (i < s98Var.d0.getChildCount()) {
            View childAt = s98Var.d0.getChildAt(i);
            if (childAt instanceof r98) {
                s98Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        s98Var.B1();
        s98Var.r1.clear();
        s98Var.q1.clear();
        s98Var.E.values.clear();
        s98Var.V1();
    }
}
