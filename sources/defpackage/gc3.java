package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class gc3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ub9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final lc3 e;

    public gc3(lc3 lc3Var, ub9 ub9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = lc3Var;
        this.b = ub9Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                View view = this.c;
                view.setAlpha(1.0f);
                if (this.e.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ub9 ub9Var = this.b;
        lc3 lc3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (lc3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                lc3Var.Q();
                lc3Var.d(ub9Var);
                lc3Var.A.remove(ub9Var);
                lc3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                lc3Var.M();
                lc3Var.u(ub9Var);
                lc3Var.y.remove(ub9Var);
                lc3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public gc3(lc3 lc3Var, ub9 ub9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = lc3Var;
        this.b = ub9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
