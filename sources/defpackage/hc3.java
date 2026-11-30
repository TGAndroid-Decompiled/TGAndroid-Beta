package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class hc3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ub9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final vpa h;

    public hc3(vpa vpaVar, ub9 ub9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = vpaVar;
        this.b = ub9Var;
        this.c = i;
        this.d = view;
        this.e = i2;
        this.f = viewPropertyAnimator;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        int i = this.e;
        int i2 = this.c;
        View view = this.d;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i != 0) {
                    view.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i != 0) {
                    view.setTranslationY(0.0f);
                }
                View view2 = this.b.a;
                if (view2 instanceof ag3) {
                    ((ag3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof qk3) {
                    ((qk3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ub9 ub9Var = this.b;
        vpa vpaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                lc3 lc3Var = (lc3) vpaVar;
                lc3Var.P(ub9Var);
                lc3Var.v(ub9Var);
                lc3Var.z.remove(ub9Var);
                lc3Var.G();
                lc3Var.z(ub9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                ei3 ei3Var = (ei3) vpaVar;
                ei3Var.v(ub9Var);
                ei3Var.w.remove(ub9Var);
                ei3Var.A();
                View view = ub9Var.a;
                if (view instanceof ag3) {
                    ((ag3) view).setMoving(false);
                } else if (view instanceof qk3) {
                    ((qk3) view).a = false;
                }
                View view2 = this.d;
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
