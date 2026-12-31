package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class lm3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final rc9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final kj3 e;

    public lm3(kj3 kj3Var, rc9 rc9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = kj3Var;
        this.b = rc9Var;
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
        rc9 rc9Var = this.b;
        kj3 kj3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                kj3Var.d(rc9Var);
                kj3Var.x.remove(rc9Var);
                kj3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                kj3Var.u(rc9Var);
                kj3Var.v.remove(rc9Var);
                kj3Var.A();
                View view = rc9Var.a;
                if (view instanceof hh3) {
                    ((hh3) view).setMoving(false);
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

    public lm3(kj3 kj3Var, rc9 rc9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = kj3Var;
        this.b = rc9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
