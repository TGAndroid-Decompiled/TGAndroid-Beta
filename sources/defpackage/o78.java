package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class o78 extends AnimatorListenerAdapter {
    public final byte a;
    public final p78 b;

    public o78(p78 p78Var, byte b) {
        this.a = b;
        this.b = p78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        p78 p78Var = this.b;
        switch (b) {
            case 0:
                w78 w78Var = p78Var.d;
                if (!w78Var.Q) {
                    w78Var.b0 = 1.0f;
                    w78Var.h(1.0f);
                    return;
                }
                return;
            default:
                w78 w78Var2 = p78Var.d;
                if (!w78Var2.Q) {
                    uj5 uj5Var = p78Var.c;
                    if (uj5Var != null) {
                        uj5Var.run();
                    }
                    if (joa.q == 1 && w78Var2.y.getVisibility() != 0 && (editTextBoldCursor = w78Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(w78Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
