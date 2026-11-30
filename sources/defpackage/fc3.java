package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class fc3 extends AnimatorListenerAdapter {
    public final byte a;
    public final gc3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final ic3 e;

    public fc3(ic3 ic3Var, gc3 gc3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = ic3Var;
        this.b = gc3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ic3 ic3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        gc3 gc3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (ic3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                na9 na9Var = gc3Var.a;
                ic3Var.O();
                ic3Var.d(gc3Var.a);
                ic3Var.B.remove(gc3Var.a);
                ic3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (ic3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                na9 na9Var2 = gc3Var.b;
                ic3Var.O();
                ic3Var.d(gc3Var.b);
                ic3Var.B.remove(gc3Var.b);
                ic3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                na9 na9Var = this.b.a;
                return;
            default:
                na9 na9Var2 = this.b.b;
                return;
        }
    }
}
