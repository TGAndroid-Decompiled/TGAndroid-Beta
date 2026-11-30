package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class jl3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ub9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final ei3 e;

    public jl3(ei3 ei3Var, ub9 ub9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = ei3Var;
        this.b = ub9Var;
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
        ub9 ub9Var = this.b;
        ei3 ei3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                ei3Var.d(ub9Var);
                ei3Var.x.remove(ub9Var);
                ei3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                ei3Var.u(ub9Var);
                ei3Var.v.remove(ub9Var);
                ei3Var.A();
                View view = ub9Var.a;
                if (view instanceof ag3) {
                    ((ag3) view).setMoving(false);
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

    public jl3(ei3 ei3Var, ub9 ub9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = ei3Var;
        this.b = ub9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
