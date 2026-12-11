package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i68 extends AnimatorListenerAdapter {
    public final byte a;
    public final j68 b;

    public i68(j68 j68Var, byte b) {
        this.a = b;
        this.b = j68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        j68 j68Var = this.b;
        switch (b) {
            case 0:
                q68 q68Var = j68Var.d;
                if (!q68Var.Q) {
                    q68Var.b0 = 1.0f;
                    q68Var.h(1.0f);
                    return;
                }
                return;
            default:
                q68 q68Var2 = j68Var.d;
                if (!q68Var2.Q) {
                    ti5 ti5Var = j68Var.c;
                    if (ti5Var != null) {
                        ti5Var.run();
                    }
                    if (uma.q == 1 && q68Var2.y.getVisibility() != 0 && (editTextBoldCursor = q68Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        am.H3(q68Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
