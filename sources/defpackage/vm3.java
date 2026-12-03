package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class vm3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final pd9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final rj3 e;

    public vm3(rj3 rj3Var, pd9 pd9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = rj3Var;
        this.b = pd9Var;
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
        pd9 pd9Var = this.b;
        rj3 rj3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                rj3Var.d(pd9Var);
                rj3Var.x.remove(pd9Var);
                rj3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                rj3Var.u(pd9Var);
                rj3Var.v.remove(pd9Var);
                rj3Var.A();
                View view = pd9Var.a;
                if (view instanceof nh3) {
                    ((nh3) view).setMoving(false);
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

    public vm3(rj3 rj3Var, pd9 pd9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = rj3Var;
        this.b = pd9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
