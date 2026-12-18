package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class mg3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ng3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final pg3 e;

    public mg3(pg3 pg3Var, ng3 ng3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = pg3Var;
        this.b = ng3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pg3 pg3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        ng3 ng3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (pg3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                co9 co9Var = ng3Var.a;
                pg3Var.O();
                pg3Var.d(ng3Var.a);
                pg3Var.B.remove(ng3Var.a);
                pg3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (pg3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                co9 co9Var2 = ng3Var.b;
                pg3Var.O();
                pg3Var.d(ng3Var.b);
                pg3Var.B.remove(ng3Var.b);
                pg3Var.G();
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
