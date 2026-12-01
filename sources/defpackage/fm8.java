package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final mm8 b;

    public fm8(mm8 mm8Var, byte b) {
        this.a = b;
        this.b = mm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mm8 mm8Var = this.b;
        switch (b) {
            case 0:
                mm8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                mm8Var.S.setTranslationY(0.0f);
                return;
            default:
                mm8Var.S.setTranslationY(0.0f);
                mm8Var.n0();
                return;
        }
    }
}
