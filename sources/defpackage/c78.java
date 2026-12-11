package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class c78 implements Runnable {
    public final byte a;
    public final m88 b;

    public c78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = m88Var.a0;
                if (viewGroupArr != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
                    m88Var.Z[0].requestFocus();
                    am.H3(m88Var.Z[0]);
                    return;
                }
                return;
            case 1:
                m88Var.presentFragment(m88Var.i1, true);
                m88Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = m88Var.b0;
                if (editTextBoldCursorArr != null) {
                    m88Var.M1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                am.H3(m88Var.Z[2]);
                return;
            case 4:
                m88Var.B1();
                return;
            case 5:
                break;
            default:
                m88Var.finishFragment();
                return;
        }
        while (i < m88Var.d0.getChildCount()) {
            View childAt = m88Var.d0.getChildAt(i);
            if (childAt instanceof l88) {
                m88Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        m88Var.B1();
        m88Var.r1.clear();
        m88Var.q1.clear();
        m88Var.E.values.clear();
        m88Var.V1();
    }
}
