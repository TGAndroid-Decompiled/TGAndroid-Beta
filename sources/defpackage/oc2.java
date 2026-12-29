package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class oc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final pe3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final rc2 e;

    public oc2(rc2 rc2Var, pe3 pe3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = rc2Var;
        this.b = pe3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        rc2 rc2Var = this.e;
        pe3 pe3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof pd2) {
                    ((pd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (rc2Var.B.remove(pe3Var.a)) {
                    rc2Var.d(pe3Var.a);
                    rc2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof pd2) {
                    ((pd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (rc2Var.B.remove(pe3Var.b)) {
                    rc2Var.d(pe3Var.b);
                    rc2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ci9 ci9Var = this.b.a;
                return;
            default:
                ci9 ci9Var2 = this.b.b;
                return;
        }
    }
}
