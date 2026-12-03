package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class nc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final xd3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final qc2 e;

    public nc2(qc2 qc2Var, xd3 xd3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = qc2Var;
        this.b = xd3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        qc2 qc2Var = this.e;
        xd3 xd3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof md2) {
                    ((md2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (qc2Var.B.remove(xd3Var.a)) {
                    qc2Var.d(xd3Var.a);
                    qc2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof md2) {
                    ((md2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (qc2Var.B.remove(xd3Var.b)) {
                    qc2Var.d(xd3Var.b);
                    qc2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                pd9 pd9Var = this.b.a;
                return;
            default:
                pd9 pd9Var2 = this.b.b;
                return;
        }
    }
}
