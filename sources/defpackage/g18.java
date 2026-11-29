package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g18 extends AnimatorListenerAdapter {
    public final byte a;
    public final h18 b;

    public g18(h18 h18Var, byte b) {
        this.a = b;
        this.b = h18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        h18 h18Var = this.b;
        switch (b) {
            case 0:
                o18 o18Var = h18Var.d;
                if (!o18Var.Q) {
                    o18Var.b0 = 1.0f;
                    o18Var.h(1.0f);
                    return;
                }
                return;
            default:
                o18 o18Var2 = h18Var.d;
                if (!o18Var2.Q) {
                    hi5 hi5Var = h18Var.c;
                    if (hi5Var != null) {
                        hi5Var.run();
                    }
                    if (rha.q == 1 && o18Var2.y.getVisibility() != 0 && (editTextBoldCursor = o18Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        hm.E3(o18Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
