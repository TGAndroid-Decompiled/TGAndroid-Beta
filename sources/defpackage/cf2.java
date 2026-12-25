package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class cf2 extends AnimatorListenerAdapter {
    public final byte a;
    public final ph3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final ff2 e;

    public cf2(ff2 ff2Var, ph3 ph3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = ff2Var;
        this.b = ph3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        ff2 ff2Var = this.e;
        ph3 ph3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof dg2) {
                    ((dg2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (ff2Var.B.remove(ph3Var.a)) {
                    ff2Var.d(ph3Var.a);
                    ff2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof dg2) {
                    ((dg2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (ff2Var.B.remove(ph3Var.b)) {
                    ff2Var.d(ph3Var.b);
                    ff2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                vo9 vo9Var = this.b.a;
                return;
            default:
                vo9 vo9Var2 = this.b.b;
                return;
        }
    }
}
