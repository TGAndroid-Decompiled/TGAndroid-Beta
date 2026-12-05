package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ud3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ue9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final eta h;

    public ud3(eta etaVar, ue9 ue9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = etaVar;
        this.b = ue9Var;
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
                if (view2 instanceof mh3) {
                    ((mh3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof bm3) {
                    ((bm3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ue9 ue9Var = this.b;
        eta etaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                yd3 yd3Var = (yd3) etaVar;
                yd3Var.P(ue9Var);
                yd3Var.v(ue9Var);
                yd3Var.z.remove(ue9Var);
                yd3Var.G();
                yd3Var.z(ue9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                qj3 qj3Var = (qj3) etaVar;
                qj3Var.v(ue9Var);
                qj3Var.w.remove(ue9Var);
                qj3Var.A();
                View view = ue9Var.a;
                if (view instanceof mh3) {
                    ((mh3) view).setMoving(false);
                } else if (view instanceof bm3) {
                    ((bm3) view).a = false;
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
