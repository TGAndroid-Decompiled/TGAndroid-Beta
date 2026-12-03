package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class v38 extends AnimatorListenerAdapter {
    public final byte a;
    public final w38 b;

    public v38(w38 w38Var, byte b) {
        this.a = b;
        this.b = w38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        w38 w38Var = this.b;
        switch (b) {
            case 0:
                d48 d48Var = w38Var.d;
                if (!d48Var.Q) {
                    d48Var.b0 = 1.0f;
                    d48Var.h(1.0f);
                    return;
                }
                return;
            default:
                d48 d48Var2 = w38Var.d;
                if (!d48Var2.Q) {
                    nk5 nk5Var = w38Var.c;
                    if (nk5Var != null) {
                        nk5Var.run();
                    }
                    if (lka.p == 1 && d48Var2.y.getVisibility() != 0 && (editTextBoldCursor = d48Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        ol.F3(d48Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
