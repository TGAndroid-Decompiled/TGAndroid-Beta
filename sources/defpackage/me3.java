package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class me3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ci9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final re3 e;

    public me3(re3 re3Var, ci9 ci9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = re3Var;
        this.b = ci9Var;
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
        ci9 ci9Var = this.b;
        re3 re3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (re3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                re3Var.Q();
                re3Var.d(ci9Var);
                re3Var.A.remove(ci9Var);
                re3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                re3Var.M();
                re3Var.u(ci9Var);
                re3Var.y.remove(ci9Var);
                re3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public me3(re3 re3Var, ci9 ci9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = re3Var;
        this.b = ci9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
