package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class le3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final kg9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final qe3 e;

    public le3(qe3 qe3Var, kg9 kg9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = qe3Var;
        this.b = kg9Var;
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
        kg9 kg9Var = this.b;
        qe3 qe3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (qe3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                qe3Var.Q();
                qe3Var.d(kg9Var);
                qe3Var.A.remove(kg9Var);
                qe3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                qe3Var.M();
                qe3Var.u(kg9Var);
                qe3Var.y.remove(kg9Var);
                qe3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public le3(qe3 qe3Var, kg9 kg9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = qe3Var;
        this.b = kg9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
