package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j98 extends AnimatorListenerAdapter {
    public final byte a;
    public final k98 b;

    public j98(k98 k98Var, byte b) {
        this.a = b;
        this.b = k98Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        k98 k98Var = this.b;
        switch (b) {
            case 0:
                r98 r98Var = k98Var.d;
                if (!r98Var.T) {
                    r98Var.e0 = 1.0f;
                    r98Var.h(1.0f);
                    return;
                }
                return;
            default:
                r98 r98Var2 = k98Var.d;
                if (!r98Var2.T) {
                    m66 m66Var = k98Var.c;
                    if (m66Var != null) {
                        m66Var.run();
                    }
                    if (apa.p == 1 && r98Var2.y.getVisibility() != 0 && (editTextBoldCursor = r98Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        nm.J3(r98Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
