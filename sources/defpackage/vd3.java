package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class vd3 extends AnimatorListenerAdapter {
    public final byte a;
    public final wd3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final yd3 e;

    public vd3(yd3 yd3Var, wd3 wd3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = yd3Var;
        this.b = wd3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yd3 yd3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        wd3 wd3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (yd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                od9 od9Var = wd3Var.a;
                yd3Var.O();
                yd3Var.d(wd3Var.a);
                yd3Var.B.remove(wd3Var.a);
                yd3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (yd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                od9 od9Var2 = wd3Var.b;
                yd3Var.O();
                yd3Var.d(wd3Var.b);
                yd3Var.B.remove(wd3Var.b);
                yd3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                od9 od9Var = this.b.a;
                return;
            default:
                od9 od9Var2 = this.b.b;
                return;
        }
    }
}
