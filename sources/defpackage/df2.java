package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class df2 extends AnimatorListenerAdapter {
    public final byte a;
    public final rh3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final gf2 e;

    public df2(gf2 gf2Var, rh3 rh3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = gf2Var;
        this.b = rh3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        gf2 gf2Var = this.e;
        rh3 rh3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof eg2) {
                    ((eg2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (gf2Var.B.remove(rh3Var.a)) {
                    gf2Var.d(rh3Var.a);
                    gf2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof eg2) {
                    ((eg2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (gf2Var.B.remove(rh3Var.b)) {
                    gf2Var.d(rh3Var.b);
                    gf2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                vp9 vp9Var = this.b.a;
                return;
            default:
                vp9 vp9Var2 = this.b.b;
                return;
        }
    }
}
