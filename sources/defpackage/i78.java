package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i78 extends AnimatorListenerAdapter {
    public final byte a;
    public final j78 b;

    public i78(j78 j78Var, byte b) {
        this.a = b;
        this.b = j78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        j78 j78Var = this.b;
        switch (b) {
            case 0:
                q78 q78Var = j78Var.d;
                if (!q78Var.Q) {
                    q78Var.b0 = 1.0f;
                    q78Var.h(1.0f);
                    return;
                }
                return;
            default:
                q78 q78Var2 = j78Var.d;
                if (!q78Var2.Q) {
                    pj5 pj5Var = j78Var.c;
                    if (pj5Var != null) {
                        pj5Var.run();
                    }
                    if (doa.q == 1 && q78Var2.y.getVisibility() != 0 && (editTextBoldCursor = q78Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(q78Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
