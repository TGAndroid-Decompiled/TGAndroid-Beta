package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class um3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ue9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final qj3 e;

    public um3(qj3 qj3Var, ue9 ue9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = qj3Var;
        this.b = ue9Var;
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
        ue9 ue9Var = this.b;
        qj3 qj3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                qj3Var.d(ue9Var);
                qj3Var.x.remove(ue9Var);
                qj3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                qj3Var.u(ue9Var);
                qj3Var.v.remove(ue9Var);
                qj3Var.A();
                View view = ue9Var.a;
                if (view instanceof mh3) {
                    ((mh3) view).setMoving(false);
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

    public um3(qj3 qj3Var, ue9 ue9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = qj3Var;
        this.b = ue9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
