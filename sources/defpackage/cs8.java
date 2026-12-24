package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cs8 extends AnimatorListenerAdapter {
    public final byte a;
    public final js8 b;

    public cs8(js8 js8Var, byte b) {
        this.a = b;
        this.b = js8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        js8 js8Var = this.b;
        switch (b) {
            case 0:
                js8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                js8Var.S.setTranslationY(0.0f);
                return;
            default:
                js8Var.S.setTranslationY(0.0f);
                js8Var.n0();
                return;
        }
    }
}
