package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class kg3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final co9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final pg3 e;

    public kg3(pg3 pg3Var, co9 co9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = pg3Var;
        this.b = co9Var;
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
        co9 co9Var = this.b;
        pg3 pg3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (pg3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                pg3Var.Q();
                pg3Var.d(co9Var);
                pg3Var.A.remove(co9Var);
                pg3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                pg3Var.M();
                pg3Var.u(co9Var);
                pg3Var.y.remove(co9Var);
                pg3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public kg3(pg3 pg3Var, co9 co9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = pg3Var;
        this.b = co9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
