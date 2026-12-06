package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class pc2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ef9 c;
    public final uc2 d;

    public pc2(uc2 uc2Var, ef9 ef9Var, View view) {
        this.d = uc2Var;
        this.c = ef9Var;
        this.b = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.setAlpha(1.0f);
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ef9 ef9Var = this.c;
        uc2 uc2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (uc2Var.y.remove(ef9Var)) {
                    uc2Var.u(ef9Var);
                    uc2Var.G();
                    return;
                }
                return;
            default:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                if (uc2Var.A.remove(ef9Var)) {
                    uc2Var.d(ef9Var);
                    uc2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public pc2(uc2 uc2Var, View view, ef9 ef9Var) {
        this.d = uc2Var;
        this.b = view;
        this.c = ef9Var;
    }

    private final void a(Animator animator) {
    }
}
