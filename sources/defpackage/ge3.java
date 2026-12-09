package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ge3 extends AnimatorListenerAdapter {
    public final byte a;
    public final he3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final je3 e;

    public ge3(je3 je3Var, he3 he3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = je3Var;
        this.b = he3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        je3 je3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        he3 he3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (je3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ig9 ig9Var = he3Var.a;
                je3Var.O();
                je3Var.d(he3Var.a);
                je3Var.B.remove(he3Var.a);
                je3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (je3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ig9 ig9Var2 = he3Var.b;
                je3Var.O();
                je3Var.d(he3Var.b);
                je3Var.B.remove(he3Var.b);
                je3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ig9 ig9Var = this.b.a;
                return;
            default:
                ig9 ig9Var2 = this.b.b;
                return;
        }
    }
}
