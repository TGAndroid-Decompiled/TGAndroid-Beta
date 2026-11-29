package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ed3 extends AnimatorListenerAdapter {
    public final byte a;
    public final fd3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final hd3 e;

    public ed3(hd3 hd3Var, fd3 fd3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = hd3Var;
        this.b = fd3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hd3 hd3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        fd3 fd3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (hd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                xa9 xa9Var = fd3Var.a;
                hd3Var.O();
                hd3Var.d(fd3Var.a);
                hd3Var.B.remove(fd3Var.a);
                hd3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (hd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                xa9 xa9Var2 = fd3Var.b;
                hd3Var.O();
                hd3Var.d(fd3Var.b);
                hd3Var.B.remove(fd3Var.b);
                hd3Var.G();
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
