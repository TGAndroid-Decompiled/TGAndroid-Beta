package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class dd3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xa9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final woa h;

    public dd3(woa woaVar, xa9 xa9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = woaVar;
        this.b = xa9Var;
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
                if (view2 instanceof xg3) {
                    ((xg3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof ll3) {
                    ((ll3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xa9 xa9Var = this.b;
        woa woaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                hd3 hd3Var = (hd3) woaVar;
                hd3Var.P(xa9Var);
                hd3Var.v(xa9Var);
                hd3Var.z.remove(xa9Var);
                hd3Var.G();
                hd3Var.z(xa9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                zi3 zi3Var = (zi3) woaVar;
                zi3Var.v(xa9Var);
                zi3Var.w.remove(xa9Var);
                zi3Var.A();
                View view = xa9Var.a;
                if (view instanceof xg3) {
                    ((xg3) view).setMoving(false);
                } else if (view instanceof ll3) {
                    ((ll3) view).a = false;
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
