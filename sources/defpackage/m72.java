package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m72 extends AnimatorListenerAdapter {
    public final byte a;
    public final d82 b;

    public m72(d82 d82Var, byte b) {
        this.a = b;
        this.b = d82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d82 d82Var = this.b;
        switch (b) {
            case 0:
                d82Var.F.setTranslationY(0.0f);
                return;
            case 1:
                d82Var.F.setTranslationY(0.0f);
                return;
            default:
                d82Var.g1 = false;
                d82Var.F.setTranslationY(0.0f);
                d82Var.a0();
                return;
        }
    }
}
