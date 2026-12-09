package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class uc2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ig9 c;
    public final zc2 d;

    public uc2(zc2 zc2Var, ig9 ig9Var, View view) {
        this.d = zc2Var;
        this.c = ig9Var;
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
        ig9 ig9Var = this.c;
        zc2 zc2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (zc2Var.y.remove(ig9Var)) {
                    zc2Var.u(ig9Var);
                    zc2Var.G();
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
                if (zc2Var.A.remove(ig9Var)) {
                    zc2Var.d(ig9Var);
                    zc2Var.G();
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

    public uc2(zc2 zc2Var, View view, ig9 ig9Var) {
        this.d = zc2Var;
        this.b = view;
        this.c = ig9Var;
    }

    private final void a(Animator animator) {
    }
}
