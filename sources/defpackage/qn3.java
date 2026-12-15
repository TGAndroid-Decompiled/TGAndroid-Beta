package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class qn3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final fh9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final nk3 e;

    public qn3(nk3 nk3Var, fh9 fh9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = nk3Var;
        this.b = fh9Var;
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
        fh9 fh9Var = this.b;
        nk3 nk3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                nk3Var.d(fh9Var);
                nk3Var.x.remove(fh9Var);
                nk3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                nk3Var.u(fh9Var);
                nk3Var.v.remove(fh9Var);
                nk3Var.A();
                View view = fh9Var.a;
                if (view instanceof ki3) {
                    ((ki3) view).setMoving(false);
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

    public qn3(nk3 nk3Var, fh9 fh9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = nk3Var;
        this.b = fh9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
