package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class gb2 extends AnimatorListenerAdapter {
    public final byte a;
    public final yc3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final jb2 e;

    public gb2(jb2 jb2Var, yc3 yc3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = jb2Var;
        this.b = yc3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        jb2 jb2Var = this.e;
        yc3 yc3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof hc2) {
                    ((hc2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (jb2Var.B.remove(yc3Var.a)) {
                    jb2Var.d(yc3Var.a);
                    jb2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof hc2) {
                    ((hc2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (jb2Var.B.remove(yc3Var.b)) {
                    jb2Var.d(yc3Var.b);
                    jb2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                rc9 rc9Var = this.b.a;
                return;
            default:
                rc9 rc9Var2 = this.b.b;
                return;
        }
    }
}
