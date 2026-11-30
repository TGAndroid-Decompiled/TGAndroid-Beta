package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ec3 extends AnimatorListenerAdapter {
    public final byte a;
    public final na9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final ooa h;

    public ec3(ooa ooaVar, na9 na9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = ooaVar;
        this.b = na9Var;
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
                if (view2 instanceof xf3) {
                    ((xf3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof ok3) {
                    ((ok3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        na9 na9Var = this.b;
        ooa ooaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                ic3 ic3Var = (ic3) ooaVar;
                ic3Var.P(na9Var);
                ic3Var.v(na9Var);
                ic3Var.z.remove(na9Var);
                ic3Var.G();
                ic3Var.z(na9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                bi3 bi3Var = (bi3) ooaVar;
                bi3Var.v(na9Var);
                bi3Var.w.remove(na9Var);
                bi3Var.A();
                View view = na9Var.a;
                if (view instanceof xf3) {
                    ((xf3) view).setMoving(false);
                } else if (view instanceof ok3) {
                    ((ok3) view).a = false;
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
