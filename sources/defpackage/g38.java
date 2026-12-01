package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g38 extends AnimatorListenerAdapter {
    public final byte a;
    public final h38 b;

    public g38(h38 h38Var, byte b) {
        this.a = b;
        this.b = h38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        h38 h38Var = this.b;
        switch (b) {
            case 0:
                o38 o38Var = h38Var.d;
                if (!o38Var.Q) {
                    o38Var.b0 = 1.0f;
                    o38Var.h(1.0f);
                    return;
                }
                return;
            default:
                o38 o38Var2 = h38Var.d;
                if (!o38Var2.Q) {
                    uj5 uj5Var = h38Var.c;
                    if (uj5Var != null) {
                        uj5Var.run();
                    }
                    if (vja.q == 1 && o38Var2.y.getVisibility() != 0 && (editTextBoldCursor = o38Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(o38Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
