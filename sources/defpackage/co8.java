package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class co8 extends AnimatorListenerAdapter {
    public final byte a;
    public final jo8 b;

    public co8(jo8 jo8Var, byte b) {
        this.a = b;
        this.b = jo8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jo8 jo8Var = this.b;
        switch (b) {
            case 0:
                jo8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                jo8Var.S.setTranslationY(0.0f);
                return;
            default:
                jo8Var.S.setTranslationY(0.0f);
                jo8Var.n0();
                return;
        }
    }
}
