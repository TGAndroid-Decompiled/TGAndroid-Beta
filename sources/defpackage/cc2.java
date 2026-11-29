package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class cc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final fd3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final fc2 e;

    public cc2(fc2 fc2Var, fd3 fd3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = fc2Var;
        this.b = fd3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        fc2 fc2Var = this.e;
        fd3 fd3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof bd2) {
                    ((bd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (fc2Var.B.remove(fd3Var.a)) {
                    fc2Var.d(fd3Var.a);
                    fc2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof bd2) {
                    ((bd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (fc2Var.B.remove(fd3Var.b)) {
                    fc2Var.d(fd3Var.b);
                    fc2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                xa9 xa9Var = this.b.a;
                return;
            default:
                xa9 xa9Var2 = this.b.b;
                return;
        }
    }
}
