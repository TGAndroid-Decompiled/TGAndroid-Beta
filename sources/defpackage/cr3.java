package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class cr3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final pp9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final yn3 e;

    public cr3(yn3 yn3Var, pp9 pp9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = yn3Var;
        this.b = pp9Var;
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
        pp9 pp9Var = this.b;
        yn3 yn3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                yn3Var.d(pp9Var);
                yn3Var.x.remove(pp9Var);
                yn3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                yn3Var.u(pp9Var);
                yn3Var.v.remove(pp9Var);
                yn3Var.A();
                View view = pp9Var.a;
                if (view instanceof vl3) {
                    ((vl3) view).setMoving(false);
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

    public cr3(yn3 yn3Var, pp9 pp9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = yn3Var;
        this.b = pp9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
