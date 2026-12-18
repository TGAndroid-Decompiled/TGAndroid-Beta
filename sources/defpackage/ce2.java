package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ce2 extends AnimatorListenerAdapter {
    public final byte a;
    public final ng3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final fe2 e;

    public ce2(fe2 fe2Var, ng3 ng3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = fe2Var;
        this.b = ng3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        fe2 fe2Var = this.e;
        ng3 ng3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof bf2) {
                    ((bf2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (fe2Var.B.remove(ng3Var.a)) {
                    fe2Var.d(ng3Var.a);
                    fe2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof bf2) {
                    ((bf2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (fe2Var.B.remove(ng3Var.b)) {
                    fe2Var.d(ng3Var.b);
                    fe2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                co9 co9Var = this.b.a;
                return;
            default:
                co9 co9Var2 = this.b.b;
                return;
        }
    }
}
