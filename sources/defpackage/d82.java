package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d82 extends AnimatorListenerAdapter {
    public final byte a;
    public final v82 b;

    public d82(v82 v82Var, byte b) {
        this.a = b;
        this.b = v82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.Q.setTranslationY(0.0f);
                return;
            case 1:
                v82Var.Q.setTranslationY(0.0f);
                return;
            default:
                v82Var.r1 = false;
                v82Var.Q.setTranslationY(0.0f);
                v82Var.p0();
                return;
        }
    }
}
