package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class an3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ef9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final wj3 e;

    public an3(wj3 wj3Var, ef9 ef9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = wj3Var;
        this.b = ef9Var;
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
        ef9 ef9Var = this.b;
        wj3 wj3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                wj3Var.d(ef9Var);
                wj3Var.x.remove(ef9Var);
                wj3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                wj3Var.u(ef9Var);
                wj3Var.v.remove(ef9Var);
                wj3Var.A();
                View view = ef9Var.a;
                if (view instanceof sh3) {
                    ((sh3) view).setMoving(false);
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

    public an3(wj3 wj3Var, ef9 ef9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = wj3Var;
        this.b = ef9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
