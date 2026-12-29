package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ea8 implements Runnable {
    public final byte a;
    public final mb8 b;

    public ea8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = mb8Var.d0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    mb8Var.c0[0].requestFocus();
                    nm.J3(mb8Var.c0[0]);
                    return;
                }
                return;
            case 1:
                mb8Var.presentFragment(mb8Var.l1, true);
                mb8Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = mb8Var.e0;
                if (editTextBoldCursorArr != null) {
                    mb8Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                nm.J3(mb8Var.c0[2]);
                return;
            case 4:
                break;
            case 5:
                mb8Var.I1();
                return;
            default:
                mb8Var.finishFragment();
                return;
        }
        while (i < mb8Var.g0.getChildCount()) {
            View childAt = mb8Var.g0.getChildAt(i);
            if (childAt instanceof lb8) {
                mb8Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        mb8Var.I1();
        mb8Var.u1.clear();
        mb8Var.t1.clear();
        mb8Var.H.values.clear();
        mb8Var.c2();
    }
}
