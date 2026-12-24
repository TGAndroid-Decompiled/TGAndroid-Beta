package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class qh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final rh3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final th3 e;

    public qh3(th3 th3Var, rh3 rh3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = th3Var;
        this.b = rh3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        th3 th3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        rh3 rh3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (th3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                vp9 vp9Var = rh3Var.a;
                th3Var.O();
                th3Var.d(rh3Var.a);
                th3Var.B.remove(rh3Var.a);
                th3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (th3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                vp9 vp9Var2 = rh3Var.b;
                th3Var.O();
                th3Var.d(rh3Var.b);
                th3Var.B.remove(rh3Var.b);
                th3Var.G();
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
