package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class c28 extends AnimatorListenerAdapter {
    public final byte a;
    public final d28 b;

    public c28(d28 d28Var, byte b) {
        this.a = b;
        this.b = d28Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        d28 d28Var = this.b;
        switch (b) {
            case 0:
                k28 k28Var = d28Var.d;
                if (!k28Var.Q) {
                    k28Var.b0 = 1.0f;
                    k28Var.h(1.0f);
                    return;
                }
                return;
            default:
                k28 k28Var2 = d28Var.d;
                if (!k28Var2.Q) {
                    qi5 qi5Var = d28Var.c;
                    if (qi5Var != null) {
                        qi5Var.run();
                    }
                    if (qia.q == 1 && k28Var2.y.getVisibility() != 0 && (editTextBoldCursor = k28Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        hl.F3(k28Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
