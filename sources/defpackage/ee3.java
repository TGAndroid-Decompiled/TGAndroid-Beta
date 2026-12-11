package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ee3 extends AnimatorListenerAdapter {
    public final byte a;
    public final fe3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final he3 e;

    public ee3(he3 he3Var, fe3 fe3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = he3Var;
        this.b = fe3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        he3 he3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        fe3 fe3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (he3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                zf9 zf9Var = fe3Var.a;
                he3Var.O();
                he3Var.d(fe3Var.a);
                he3Var.B.remove(fe3Var.a);
                he3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (he3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                zf9 zf9Var2 = fe3Var.b;
                he3Var.O();
                he3Var.d(fe3Var.b);
                he3Var.B.remove(fe3Var.b);
                he3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                zf9 zf9Var = this.b.a;
                return;
            default:
                zf9 zf9Var2 = this.b.b;
                return;
        }
    }
}
