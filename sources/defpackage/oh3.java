package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class oh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ph3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final rh3 e;

    public oh3(rh3 rh3Var, ph3 ph3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = rh3Var;
        this.b = ph3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rh3 rh3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        ph3 ph3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (rh3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                vo9 vo9Var = ph3Var.a;
                rh3Var.O();
                rh3Var.d(ph3Var.a);
                rh3Var.B.remove(ph3Var.a);
                rh3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (rh3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                vo9 vo9Var2 = ph3Var.b;
                rh3Var.O();
                rh3Var.d(ph3Var.b);
                rh3Var.B.remove(ph3Var.b);
                rh3Var.G();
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
