package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ad3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final zc9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final fd3 e;

    public ad3(fd3 fd3Var, zc9 zc9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = fd3Var;
        this.b = zc9Var;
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
        zc9 zc9Var = this.b;
        fd3 fd3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (fd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                fd3Var.Q();
                fd3Var.d(zc9Var);
                fd3Var.A.remove(zc9Var);
                fd3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                fd3Var.M();
                fd3Var.u(zc9Var);
                fd3Var.y.remove(zc9Var);
                fd3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public ad3(fd3 fd3Var, zc9 zc9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = fd3Var;
        this.b = zc9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
