package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nb6 extends AnimatorListenerAdapter {
    public final byte a;
    public final wb6 b;

    public nb6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                wb6Var.O1.setTranslationY(0.0f);
                return;
            default:
                wb6Var.R1 = false;
                wb6Var.O1.setTranslationY(0.0f);
                wb6Var.e0();
                return;
        }
    }
}
