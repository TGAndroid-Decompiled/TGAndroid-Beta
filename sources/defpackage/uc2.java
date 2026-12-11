package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class uc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final fe3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final xc2 e;

    public uc2(xc2 xc2Var, fe3 fe3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = xc2Var;
        this.b = fe3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        xc2 xc2Var = this.e;
        fe3 fe3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof td2) {
                    ((td2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (xc2Var.B.remove(fe3Var.a)) {
                    xc2Var.d(fe3Var.a);
                    xc2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof td2) {
                    ((td2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (xc2Var.B.remove(fe3Var.b)) {
                    xc2Var.d(fe3Var.b);
                    xc2Var.G();
                    return;
                }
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
