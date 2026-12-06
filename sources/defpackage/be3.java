package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class be3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ce3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final ee3 e;

    public be3(ee3 ee3Var, ce3 ce3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = ee3Var;
        this.b = ce3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ee3 ee3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        ce3 ce3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (ee3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ef9 ef9Var = ce3Var.a;
                ee3Var.O();
                ee3Var.d(ce3Var.a);
                ee3Var.B.remove(ce3Var.a);
                ee3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (ee3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ef9 ef9Var2 = ce3Var.b;
                ee3Var.O();
                ee3Var.d(ce3Var.b);
                ee3Var.B.remove(ce3Var.b);
                ee3Var.G();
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
