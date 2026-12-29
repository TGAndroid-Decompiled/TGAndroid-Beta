package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tr8 extends AnimatorListenerAdapter {
    public final byte a;
    public final as8 b;

    public tr8(as8 as8Var, byte b) {
        this.a = b;
        this.b = as8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        as8 as8Var = this.b;
        switch (b) {
            case 0:
                as8Var.V.setTranslationY(0.0f);
                return;
            case 1:
                as8Var.V.setTranslationY(0.0f);
                return;
            default:
                as8Var.V.setTranslationY(0.0f);
                as8Var.v0();
                return;
        }
    }
}
