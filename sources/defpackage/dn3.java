package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class dn3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final zf9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final zj3 e;

    public dn3(zj3 zj3Var, zf9 zf9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = zj3Var;
        this.b = zf9Var;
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
        zf9 zf9Var = this.b;
        zj3 zj3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                zj3Var.d(zf9Var);
                zj3Var.x.remove(zf9Var);
                zj3Var.A();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                zj3Var.u(zf9Var);
                zj3Var.v.remove(zf9Var);
                zj3Var.A();
                View view = zf9Var.a;
                if (view instanceof xh3) {
                    ((xh3) view).setMoving(false);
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

    public dn3(zj3 zj3Var, zf9 zf9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = zj3Var;
        this.b = zf9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
