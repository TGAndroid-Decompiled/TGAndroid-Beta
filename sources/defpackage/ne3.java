package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ne3 extends AnimatorListenerAdapter {
    public final byte a;
    public final oe3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final qe3 e;

    public ne3(qe3 qe3Var, oe3 oe3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = qe3Var;
        this.b = oe3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qe3 qe3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        oe3 oe3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (qe3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                kg9 kg9Var = oe3Var.a;
                qe3Var.O();
                qe3Var.d(oe3Var.a);
                qe3Var.B.remove(oe3Var.a);
                qe3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (qe3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                kg9 kg9Var2 = oe3Var.b;
                qe3Var.O();
                qe3Var.d(oe3Var.b);
                qe3Var.B.remove(oe3Var.b);
                qe3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                kg9 kg9Var = this.b.a;
                return;
            default:
                kg9 kg9Var2 = this.b.b;
                return;
        }
    }
}
