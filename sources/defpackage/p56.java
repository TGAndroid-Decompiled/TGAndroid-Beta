package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p56 extends AnimatorListenerAdapter {
    public final byte a;
    public final y56 b;

    public p56(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                y56Var.L1.setTranslationY(0.0f);
                return;
            default:
                y56Var.O1 = false;
                y56Var.L1.setTranslationY(0.0f);
                y56Var.e0();
                return;
        }
    }
}
