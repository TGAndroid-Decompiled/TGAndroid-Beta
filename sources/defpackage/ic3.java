package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ic3 extends AnimatorListenerAdapter {
    public final byte a;
    public final jc3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final lc3 e;

    public ic3(lc3 lc3Var, jc3 jc3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = lc3Var;
        this.b = jc3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lc3 lc3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        jc3 jc3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (lc3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ub9 ub9Var = jc3Var.a;
                lc3Var.O();
                lc3Var.d(jc3Var.a);
                lc3Var.B.remove(jc3Var.a);
                lc3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (lc3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ub9 ub9Var2 = jc3Var.b;
                lc3Var.O();
                lc3Var.d(jc3Var.b);
                lc3Var.B.remove(jc3Var.b);
                lc3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ub9 ub9Var = this.b.a;
                return;
            default:
                ub9 ub9Var2 = this.b.b;
                return;
        }
    }
}
