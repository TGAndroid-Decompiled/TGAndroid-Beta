package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class oh3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final vp9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final th3 e;

    public oh3(th3 th3Var, vp9 vp9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = th3Var;
        this.b = vp9Var;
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
        vp9 vp9Var = this.b;
        th3 th3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (th3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                th3Var.Q();
                th3Var.d(vp9Var);
                th3Var.A.remove(vp9Var);
                th3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                th3Var.M();
                th3Var.u(vp9Var);
                th3Var.y.remove(vp9Var);
                th3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public oh3(th3 th3Var, vp9 vp9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = th3Var;
        this.b = vp9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
