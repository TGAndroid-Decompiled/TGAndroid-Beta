package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d38 extends AnimatorListenerAdapter {
    public final byte a;
    public final e38 b;

    public d38(e38 e38Var, byte b) {
        this.a = b;
        this.b = e38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        e38 e38Var = this.b;
        switch (b) {
            case 0:
                l38 l38Var = e38Var.d;
                if (!l38Var.Q) {
                    l38Var.b0 = 1.0f;
                    l38Var.h(1.0f);
                    return;
                }
                return;
            default:
                l38 l38Var2 = e38Var.d;
                if (!l38Var2.Q) {
                    tj5 tj5Var = e38Var.c;
                    if (tj5Var != null) {
                        tj5Var.run();
                    }
                    if (sja.q == 1 && l38Var2.y.getVisibility() != 0 && (editTextBoldCursor = l38Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(l38Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
