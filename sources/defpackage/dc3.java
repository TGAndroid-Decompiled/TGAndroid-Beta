package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class dc3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final na9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final ic3 e;

    public dc3(ic3 ic3Var, na9 na9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = ic3Var;
        this.b = na9Var;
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
        na9 na9Var = this.b;
        ic3 ic3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (ic3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ic3Var.Q();
                ic3Var.d(na9Var);
                ic3Var.A.remove(na9Var);
                ic3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                ic3Var.M();
                ic3Var.u(na9Var);
                ic3Var.y.remove(na9Var);
                ic3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public dc3(ic3 ic3Var, na9 na9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = ic3Var;
        this.b = na9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
