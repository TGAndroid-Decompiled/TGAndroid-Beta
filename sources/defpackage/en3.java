package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class en3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ig9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final ak3 e;

    public en3(ak3 ak3Var, ig9 ig9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = ak3Var;
        this.b = ig9Var;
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
        ig9 ig9Var = this.b;
        ak3 ak3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                ak3Var.d(ig9Var);
                ak3Var.x.remove(ig9Var);
                ak3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                ak3Var.u(ig9Var);
                ak3Var.v.remove(ig9Var);
                ak3Var.A();
                View view = ig9Var.a;
                if (view instanceof yh3) {
                    ((yh3) view).setMoving(false);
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

    public en3(ak3 ak3Var, ig9 ig9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = ak3Var;
        this.b = ig9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
