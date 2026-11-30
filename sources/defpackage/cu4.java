package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final fu4 b;

    public cu4(fu4 fu4Var, byte b) {
        this.a = b;
        this.b = fu4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fu4 fu4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                return;
        }
    }
}
