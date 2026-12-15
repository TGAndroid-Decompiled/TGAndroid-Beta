package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class l78 extends AnimatorListenerAdapter {
    public final byte a;
    public final m78 b;

    public l78(m78 m78Var, byte b) {
        this.a = b;
        this.b = m78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        m78 m78Var = this.b;
        switch (b) {
            case 0:
                t78 t78Var = m78Var.d;
                if (!t78Var.Q) {
                    t78Var.b0 = 1.0f;
                    t78Var.h(1.0f);
                    return;
                }
                return;
            default:
                t78 t78Var2 = m78Var.d;
                if (!t78Var2.Q) {
                    rj5 rj5Var = m78Var.c;
                    if (rj5Var != null) {
                        rj5Var.run();
                    }
                    if (goa.q == 1 && t78Var2.y.getVisibility() != 0 && (editTextBoldCursor = t78Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(t78Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
