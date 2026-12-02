package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class td3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final pd9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final yd3 e;

    public td3(yd3 yd3Var, pd9 pd9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = yd3Var;
        this.b = pd9Var;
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
        pd9 pd9Var = this.b;
        yd3 yd3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (yd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                yd3Var.Q();
                yd3Var.d(pd9Var);
                yd3Var.A.remove(pd9Var);
                yd3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                yd3Var.M();
                yd3Var.u(pd9Var);
                yd3Var.y.remove(pd9Var);
                yd3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public td3(yd3 yd3Var, pd9 pd9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = yd3Var;
        this.b = pd9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
