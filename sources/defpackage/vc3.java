package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class vc3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final rc9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final ad3 e;

    public vc3(ad3 ad3Var, rc9 rc9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = ad3Var;
        this.b = rc9Var;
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
        rc9 rc9Var = this.b;
        ad3 ad3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (ad3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ad3Var.Q();
                ad3Var.d(rc9Var);
                ad3Var.A.remove(rc9Var);
                ad3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                ad3Var.M();
                ad3Var.u(rc9Var);
                ad3Var.y.remove(rc9Var);
                ad3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public vc3(ad3 ad3Var, rc9 rc9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = ad3Var;
        this.b = rc9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
