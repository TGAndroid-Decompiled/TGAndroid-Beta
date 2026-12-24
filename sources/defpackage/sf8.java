package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final tf8 b;

    public sf8(tf8 tf8Var, byte b) {
        this.a = b;
        this.b = tf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        tf8 tf8Var = this.b;
        switch (b) {
            case 0:
                ag8 ag8Var = tf8Var.d;
                if (!ag8Var.T) {
                    ag8Var.e0 = 1.0f;
                    ag8Var.h(1.0f);
                    return;
                }
                return;
            default:
                ag8 ag8Var2 = tf8Var.d;
                if (!ag8Var2.T) {
                    pc6 pc6Var = tf8Var.c;
                    if (pc6Var != null) {
                        pc6Var.run();
                    }
                    if (yxa.p == 1 && ag8Var2.y.getVisibility() != 0 && (editTextBoldCursor = ag8Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        cn.I3(ag8Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
