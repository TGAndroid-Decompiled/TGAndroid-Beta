package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class mc2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ci9 c;
    public final rc2 d;

    public mc2(rc2 rc2Var, ci9 ci9Var, View view) {
        this.d = rc2Var;
        this.c = ci9Var;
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
        ci9 ci9Var = this.c;
        rc2 rc2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (rc2Var.y.remove(ci9Var)) {
                    rc2Var.u(ci9Var);
                    rc2Var.G();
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
                if (rc2Var.A.remove(ci9Var)) {
                    rc2Var.d(ci9Var);
                    rc2Var.G();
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

    public mc2(rc2 rc2Var, View view, ci9 ci9Var) {
        this.d = rc2Var;
        this.b = view;
        this.c = ci9Var;
    }

    private final void a(Animator animator) {
    }
}
