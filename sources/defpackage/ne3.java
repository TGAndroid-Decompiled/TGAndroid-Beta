package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ne3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ci9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final zva h;

    public ne3(zva zvaVar, ci9 ci9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = zvaVar;
        this.b = ci9Var;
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
                if (view2 instanceof yi3) {
                    ((yi3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof kn3) {
                    ((kn3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ci9 ci9Var = this.b;
        zva zvaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                re3 re3Var = (re3) zvaVar;
                re3Var.P(ci9Var);
                re3Var.v(ci9Var);
                re3Var.z.remove(ci9Var);
                re3Var.G();
                re3Var.z(ci9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                bl3 bl3Var = (bl3) zvaVar;
                bl3Var.v(ci9Var);
                bl3Var.w.remove(ci9Var);
                bl3Var.A();
                View view = ci9Var.a;
                if (view instanceof yi3) {
                    ((yi3) view).setMoving(false);
                } else if (view instanceof kn3) {
                    ((kn3) view).a = false;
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
