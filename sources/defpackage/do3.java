package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class do3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ci9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final bl3 e;

    public do3(bl3 bl3Var, ci9 ci9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = bl3Var;
        this.b = ci9Var;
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
        ci9 ci9Var = this.b;
        bl3 bl3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                bl3Var.d(ci9Var);
                bl3Var.x.remove(ci9Var);
                bl3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                bl3Var.u(ci9Var);
                bl3Var.v.remove(ci9Var);
                bl3Var.A();
                View view = ci9Var.a;
                if (view instanceof yi3) {
                    ((yi3) view).setMoving(false);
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

    public do3(bl3 bl3Var, ci9 ci9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = bl3Var;
        this.b = ci9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
