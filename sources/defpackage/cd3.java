package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class cd3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final xa9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final hd3 e;

    public cd3(hd3 hd3Var, xa9 xa9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = hd3Var;
        this.b = xa9Var;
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
        xa9 xa9Var = this.b;
        hd3 hd3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (hd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                hd3Var.Q();
                hd3Var.d(xa9Var);
                hd3Var.A.remove(xa9Var);
                hd3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                hd3Var.M();
                hd3Var.u(xa9Var);
                hd3Var.y.remove(xa9Var);
                hd3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public cd3(hd3 hd3Var, xa9 xa9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = hd3Var;
        this.b = xa9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
