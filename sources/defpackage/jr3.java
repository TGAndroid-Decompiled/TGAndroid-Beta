package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class jr3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final vp9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final fo3 e;

    public jr3(fo3 fo3Var, vp9 vp9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = fo3Var;
        this.b = vp9Var;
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
        vp9 vp9Var = this.b;
        fo3 fo3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                fo3Var.d(vp9Var);
                fo3Var.x.remove(vp9Var);
                fo3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                fo3Var.u(vp9Var);
                fo3Var.v.remove(vp9Var);
                fo3Var.A();
                View view = vp9Var.a;
                if (view instanceof cm3) {
                    ((cm3) view).setMoving(false);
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

    public jr3(fo3 fo3Var, vp9 vp9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = fo3Var;
        this.b = vp9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
