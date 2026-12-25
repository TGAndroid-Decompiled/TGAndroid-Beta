package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class hr3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final vo9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final do3 e;

    public hr3(do3 do3Var, vo9 vo9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = do3Var;
        this.b = vo9Var;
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
        vo9 vo9Var = this.b;
        do3 do3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                do3Var.d(vo9Var);
                do3Var.x.remove(vo9Var);
                do3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                do3Var.u(vo9Var);
                do3Var.v.remove(vo9Var);
                do3Var.A();
                View view = vo9Var.a;
                if (view instanceof am3) {
                    ((am3) view).setMoving(false);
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

    public hr3(do3 do3Var, vo9 vo9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = do3Var;
        this.b = vo9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
