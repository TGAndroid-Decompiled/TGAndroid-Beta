package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class qe3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final hh9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final ve3 e;

    public qe3(ve3 ve3Var, hh9 hh9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = ve3Var;
        this.b = hh9Var;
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
        hh9 hh9Var = this.b;
        ve3 ve3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (ve3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ve3Var.Q();
                ve3Var.d(hh9Var);
                ve3Var.A.remove(hh9Var);
                ve3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                ve3Var.M();
                ve3Var.u(hh9Var);
                ve3Var.y.remove(hh9Var);
                ve3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public qe3(ve3 ve3Var, hh9 hh9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = ve3Var;
        this.b = hh9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
