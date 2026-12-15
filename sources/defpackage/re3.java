package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class re3 extends AnimatorListenerAdapter {
    public final byte a;
    public final hh9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final wva h;

    public re3(wva wvaVar, hh9 hh9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = wvaVar;
        this.b = hh9Var;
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
                if (view2 instanceof ki3) {
                    ((ki3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof xm3) {
                    ((xm3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hh9 hh9Var = this.b;
        wva wvaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                ve3 ve3Var = (ve3) wvaVar;
                ve3Var.P(hh9Var);
                ve3Var.v(hh9Var);
                ve3Var.z.remove(hh9Var);
                ve3Var.G();
                ve3Var.z(hh9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                nk3 nk3Var = (nk3) wvaVar;
                nk3Var.v(hh9Var);
                nk3Var.w.remove(hh9Var);
                nk3Var.A();
                View view = hh9Var.a;
                if (view instanceof ki3) {
                    ((ki3) view).setMoving(false);
                } else if (view instanceof xm3) {
                    ((xm3) view).a = false;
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
