package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class rc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final ce3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final uc2 e;

    public rc2(uc2 uc2Var, ce3 ce3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = uc2Var;
        this.b = ce3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        uc2 uc2Var = this.e;
        ce3 ce3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof qd2) {
                    ((qd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (uc2Var.B.remove(ce3Var.a)) {
                    uc2Var.d(ce3Var.a);
                    uc2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof qd2) {
                    ((qd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (uc2Var.B.remove(ce3Var.b)) {
                    uc2Var.d(ce3Var.b);
                    uc2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ef9 ef9Var = this.b.a;
                return;
            default:
                ef9 ef9Var2 = this.b.b;
                return;
        }
    }
}
