package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class em3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final xa9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final zi3 e;

    public em3(zi3 zi3Var, xa9 xa9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = zi3Var;
        this.b = xa9Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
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
        zi3 zi3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                zi3Var.d(xa9Var);
                zi3Var.x.remove(xa9Var);
                zi3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                zi3Var.u(xa9Var);
                zi3Var.v.remove(xa9Var);
                zi3Var.A();
                View view = xa9Var.a;
                if (view instanceof xg3) {
                    ((xg3) view).setMoving(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.y();
                return;
            default:
                return;
        }
    }

    public em3(zi3 zi3Var, xa9 xa9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = zi3Var;
        this.b = xa9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
