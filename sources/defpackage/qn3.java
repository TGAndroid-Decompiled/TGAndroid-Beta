package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class qn3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final bh9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final mk3 e;

    public qn3(mk3 mk3Var, bh9 bh9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = mk3Var;
        this.b = bh9Var;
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
        bh9 bh9Var = this.b;
        mk3 mk3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                mk3Var.d(bh9Var);
                mk3Var.x.remove(bh9Var);
                mk3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                mk3Var.u(bh9Var);
                mk3Var.v.remove(bh9Var);
                mk3Var.A();
                View view = bh9Var.a;
                if (view instanceof ji3) {
                    ((ji3) view).setMoving(false);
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

    public qn3(mk3 mk3Var, bh9 bh9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = mk3Var;
        this.b = bh9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
