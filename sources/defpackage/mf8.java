package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class mf8 implements Runnable {
    public final byte a;
    public final wg8 b;

    public mf8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = wg8Var.d0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    wg8Var.c0[0].requestFocus();
                    cn.I3(wg8Var.c0[0]);
                    return;
                }
                return;
            case 1:
                wg8Var.presentFragment(wg8Var.l1, true);
                wg8Var.l1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = wg8Var.e0;
                if (editTextBoldCursorArr != null) {
                    wg8Var.T1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                cn.I3(wg8Var.c0[2]);
                return;
            case 4:
                wg8Var.I1();
                return;
            case 5:
                break;
            default:
                wg8Var.finishFragment();
                return;
        }
        while (i < wg8Var.g0.getChildCount()) {
            View childAt = wg8Var.g0.getChildAt(i);
            if (childAt instanceof vg8) {
                wg8Var.g0.removeView(childAt);
                i--;
            }
            i++;
        }
        wg8Var.I1();
        wg8Var.u1.clear();
        wg8Var.t1.clear();
        wg8Var.H.values.clear();
        wg8Var.c2();
    }
}
