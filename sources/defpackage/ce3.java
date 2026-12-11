package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ce3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final zf9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final he3 e;

    public ce3(he3 he3Var, zf9 zf9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = he3Var;
        this.b = zf9Var;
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
        zf9 zf9Var = this.b;
        he3 he3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (he3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                he3Var.Q();
                he3Var.d(zf9Var);
                he3Var.A.remove(zf9Var);
                he3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                he3Var.M();
                he3Var.u(zf9Var);
                he3Var.y.remove(zf9Var);
                he3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public ce3(he3 he3Var, zf9 zf9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = he3Var;
        this.b = zf9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
