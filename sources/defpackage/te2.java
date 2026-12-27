package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class te2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final pp9 c;
    public final ye2 d;

    public te2(ye2 ye2Var, pp9 pp9Var, View view) {
        this.d = ye2Var;
        this.c = pp9Var;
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
        pp9 pp9Var = this.c;
        ye2 ye2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (ye2Var.y.remove(pp9Var)) {
                    ye2Var.u(pp9Var);
                    ye2Var.G();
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
                if (ye2Var.A.remove(pp9Var)) {
                    ye2Var.d(pp9Var);
                    ye2Var.G();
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

    public te2(ye2 ye2Var, View view, pp9 pp9Var) {
        this.d = ye2Var;
        this.b = view;
        this.c = pp9Var;
    }

    private final void a(Animator animator) {
    }
}
