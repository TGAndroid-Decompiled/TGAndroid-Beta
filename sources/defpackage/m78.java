package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m78 extends AnimatorListenerAdapter {
    public final byte a;
    public final n78 b;

    public m78(n78 n78Var, byte b) {
        this.a = b;
        this.b = n78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        n78 n78Var = this.b;
        switch (b) {
            case 0:
                u78 u78Var = n78Var.d;
                if (!u78Var.Q) {
                    u78Var.b0 = 1.0f;
                    u78Var.h(1.0f);
                    return;
                }
                return;
            default:
                u78 u78Var2 = n78Var.d;
                if (!u78Var2.Q) {
                    sj5 sj5Var = n78Var.c;
                    if (sj5Var != null) {
                        sj5Var.run();
                    }
                    if (hoa.q == 1 && u78Var2.y.getVisibility() != 0 && (editTextBoldCursor = u78Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(u78Var2.r);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
