package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class bm3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final vc9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final xi3 e;

    public bm3(xi3 xi3Var, vc9 vc9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = xi3Var;
        this.b = vc9Var;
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
        vc9 vc9Var = this.b;
        xi3 xi3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                xi3Var.d(vc9Var);
                xi3Var.x.remove(vc9Var);
                xi3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                xi3Var.u(vc9Var);
                xi3Var.v.remove(vc9Var);
                xi3Var.A();
                View view = vc9Var.a;
                if (view instanceof tg3) {
                    ((tg3) view).setMoving(false);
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

    public bm3(xi3 xi3Var, vc9 vc9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = xi3Var;
        this.b = vc9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
