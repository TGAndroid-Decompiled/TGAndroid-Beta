package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class hl3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final na9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final bi3 e;

    public hl3(bi3 bi3Var, na9 na9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = bi3Var;
        this.b = na9Var;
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
        na9 na9Var = this.b;
        bi3 bi3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                bi3Var.d(na9Var);
                bi3Var.x.remove(na9Var);
                bi3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                bi3Var.u(na9Var);
                bi3Var.v.remove(na9Var);
                bi3Var.A();
                View view = na9Var.a;
                if (view instanceof xf3) {
                    ((xf3) view).setMoving(false);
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

    public hl3(bi3 bi3Var, na9 na9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = bi3Var;
        this.b = na9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
