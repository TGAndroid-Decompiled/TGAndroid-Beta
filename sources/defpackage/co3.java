package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class co3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final kg9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final al3 e;

    public co3(al3 al3Var, kg9 kg9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = al3Var;
        this.b = kg9Var;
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
        kg9 kg9Var = this.b;
        al3 al3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                al3Var.d(kg9Var);
                al3Var.x.remove(kg9Var);
                al3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                al3Var.u(kg9Var);
                al3Var.v.remove(kg9Var);
                al3Var.A();
                View view = kg9Var.a;
                if (view instanceof xi3) {
                    ((xi3) view).setMoving(false);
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

    public co3(al3 al3Var, kg9 kg9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = al3Var;
        this.b = kg9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
