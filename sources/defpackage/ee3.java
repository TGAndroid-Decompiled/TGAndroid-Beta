package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ee3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ig9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final je3 e;

    public ee3(je3 je3Var, ig9 ig9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = je3Var;
        this.b = ig9Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                View view = this.c;
                view.setAlpha(1.0f);
                if (this.e.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ig9 ig9Var = this.b;
        je3 je3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (je3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                je3Var.Q();
                je3Var.d(ig9Var);
                je3Var.A.remove(ig9Var);
                je3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                je3Var.M();
                je3Var.u(ig9Var);
                je3Var.y.remove(ig9Var);
                je3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public ee3(je3 je3Var, ig9 ig9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = je3Var;
        this.b = ig9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
