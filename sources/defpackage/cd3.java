package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class cd3 extends AnimatorListenerAdapter {
    public final byte a;
    public final dd3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final fd3 e;

    public cd3(fd3 fd3Var, dd3 dd3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = fd3Var;
        this.b = dd3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fd3 fd3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        dd3 dd3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (fd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                yc9 yc9Var = dd3Var.a;
                fd3Var.O();
                fd3Var.d(dd3Var.a);
                fd3Var.B.remove(dd3Var.a);
                fd3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (fd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                yc9 yc9Var2 = dd3Var.b;
                fd3Var.O();
                fd3Var.d(dd3Var.b);
                fd3Var.B.remove(dd3Var.b);
                fd3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                yc9 yc9Var = this.b.a;
                return;
            default:
                yc9 yc9Var2 = this.b.b;
                return;
        }
    }
}
