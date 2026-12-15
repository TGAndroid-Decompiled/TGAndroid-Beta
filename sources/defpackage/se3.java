package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class se3 extends AnimatorListenerAdapter {
    public final byte a;
    public final te3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final ve3 e;

    public se3(ve3 ve3Var, te3 te3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = ve3Var;
        this.b = te3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ve3 ve3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        te3 te3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (ve3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                bh9 bh9Var = te3Var.a;
                ve3Var.O();
                ve3Var.d(te3Var.a);
                ve3Var.B.remove(te3Var.a);
                ve3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (ve3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                bh9 bh9Var2 = te3Var.b;
                ve3Var.O();
                ve3Var.d(te3Var.b);
                ve3Var.B.remove(te3Var.b);
                ve3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                bh9 bh9Var = this.b.a;
                return;
            default:
                bh9 bh9Var2 = this.b.b;
                return;
        }
    }
}
