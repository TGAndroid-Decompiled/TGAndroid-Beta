package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r58 implements Runnable {
    public final byte a;
    public final x68 b;

    public r58(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = x68Var.d0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    x68Var.c0[0].requestFocus();
                    pm.J3(x68Var.c0[0]);
                    return;
                }
                return;
            case 1:
                x68Var.presentFragment(x68Var.l1, true);
                x68Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = x68Var.e0;
                if (editTextBoldCursorArr != null) {
                    x68Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                pm.J3(x68Var.c0[2]);
                return;
            case 4:
                break;
            case 5:
                x68Var.I1();
                return;
            default:
                x68Var.finishFragment();
                return;
        }
        while (i < x68Var.g0.getChildCount()) {
            View childAt = x68Var.g0.getChildAt(i);
            if (childAt instanceof w68) {
                x68Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        x68Var.I1();
        x68Var.u1.clear();
        x68Var.t1.clear();
        x68Var.H.values.clear();
        x68Var.c2();
    }
}
