package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class gh3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final pp9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final lh3 e;

    public gh3(lh3 lh3Var, pp9 pp9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = lh3Var;
        this.b = pp9Var;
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
        pp9 pp9Var = this.b;
        lh3 lh3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (lh3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                lh3Var.Q();
                lh3Var.d(pp9Var);
                lh3Var.A.remove(pp9Var);
                lh3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                lh3Var.M();
                lh3Var.u(pp9Var);
                lh3Var.y.remove(pp9Var);
                lh3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public gh3(lh3 lh3Var, pp9 pp9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = lh3Var;
        this.b = pp9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
