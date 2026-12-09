package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qp8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xp8 b;

    public qp8(xp8 xp8Var, byte b) {
        this.a = b;
        this.b = xp8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xp8 xp8Var = this.b;
        switch (b) {
            case 0:
                xp8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                xp8Var.S.setTranslationY(0.0f);
                return;
            default:
                xp8Var.S.setTranslationY(0.0f);
                xp8Var.n0();
                return;
        }
    }
}
