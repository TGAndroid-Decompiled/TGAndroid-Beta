package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jo8 extends AnimatorListenerAdapter {
    public final byte a;
    public final qo8 b;

    public jo8(qo8 qo8Var, byte b) {
        this.a = b;
        this.b = qo8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qo8 qo8Var = this.b;
        switch (b) {
            case 0:
                qo8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                qo8Var.S.setTranslationY(0.0f);
                return;
            default:
                qo8Var.S.setTranslationY(0.0f);
                qo8Var.n0();
                return;
        }
    }
}
