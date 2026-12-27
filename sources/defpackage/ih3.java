package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ih3 extends AnimatorListenerAdapter {
    public final byte a;
    public final jh3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final lh3 e;

    public ih3(lh3 lh3Var, jh3 jh3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = lh3Var;
        this.b = jh3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lh3 lh3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        jh3 jh3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (lh3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                pp9 pp9Var = jh3Var.a;
                lh3Var.O();
                lh3Var.d(jh3Var.a);
                lh3Var.B.remove(jh3Var.a);
                lh3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (lh3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                pp9 pp9Var2 = jh3Var.b;
                lh3Var.O();
                lh3Var.d(jh3Var.b);
                lh3Var.B.remove(jh3Var.b);
                lh3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                pp9 pp9Var = this.b.a;
                return;
            default:
                pp9 pp9Var2 = this.b.b;
                return;
        }
    }
}
