package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b68 implements Runnable {
    public final byte a;
    public final k78 b;

    public b68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = k78Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    k78Var.Z[0].requestFocus();
                    pl.G3(k78Var.Z[0]);
                    return;
                }
                return;
            case 1:
                k78Var.presentFragment(k78Var.i1, true);
                k78Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = k78Var.b0;
                if (editTextBoldCursorArr != null) {
                    k78Var.L1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                pl.G3(k78Var.Z[2]);
                return;
            case 4:
                k78Var.A1();
                return;
            case 5:
                break;
            default:
                k78Var.finishFragment();
                return;
        }
        while (i < k78Var.d0.getChildCount()) {
            View childAt = k78Var.d0.getChildAt(i);
            if (childAt instanceof j78) {
                k78Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        k78Var.A1();
        k78Var.r1.clear();
        k78Var.q1.clear();
        k78Var.E.values.clear();
        k78Var.U1();
    }
}
