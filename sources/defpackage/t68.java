package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t68 extends AnimatorListenerAdapter {
    public final byte a;
    public final u68 b;

    public t68(u68 u68Var, byte b) {
        this.a = b;
        this.b = u68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        u68 u68Var = this.b;
        switch (b) {
            case 0:
                b78 b78Var = u68Var.d;
                if (!b78Var.Q) {
                    b78Var.b0 = 1.0f;
                    b78Var.h(1.0f);
                    return;
                }
                return;
            default:
                b78 b78Var2 = u68Var.d;
                if (!b78Var2.Q) {
                    ui5 ui5Var = u68Var.c;
                    if (ui5Var != null) {
                        ui5Var.run();
                    }
                    if (bna.q == 1 && b78Var2.y.getVisibility() != 0 && (editTextBoldCursor = b78Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(b78Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
