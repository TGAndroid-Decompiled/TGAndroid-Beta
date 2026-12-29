package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class oe3 extends AnimatorListenerAdapter {
    public final byte a;
    public final pe3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final re3 e;

    public oe3(re3 re3Var, pe3 pe3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = re3Var;
        this.b = pe3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        re3 re3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        pe3 pe3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (re3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ci9 ci9Var = pe3Var.a;
                re3Var.O();
                re3Var.d(pe3Var.a);
                re3Var.B.remove(pe3Var.a);
                re3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (re3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ci9 ci9Var2 = pe3Var.b;
                re3Var.O();
                re3Var.d(pe3Var.b);
                re3Var.B.remove(pe3Var.b);
                re3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ci9 ci9Var = this.b.a;
                return;
            default:
                ci9 ci9Var2 = this.b.b;
                return;
        }
    }
}
