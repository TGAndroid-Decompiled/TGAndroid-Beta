package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class eq3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final co9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final an3 e;

    public eq3(an3 an3Var, co9 co9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = an3Var;
        this.b = co9Var;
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
        co9 co9Var = this.b;
        an3 an3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                an3Var.d(co9Var);
                an3Var.x.remove(co9Var);
                an3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                an3Var.u(co9Var);
                an3Var.v.remove(co9Var);
                an3Var.A();
                View view = co9Var.a;
                if (view instanceof yk3) {
                    ((yk3) view).setMoving(false);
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

    public eq3(an3 an3Var, co9 co9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = an3Var;
        this.b = co9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
