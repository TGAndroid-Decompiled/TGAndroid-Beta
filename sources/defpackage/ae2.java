package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class ae2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final co9 c;
    public final fe2 d;

    public ae2(fe2 fe2Var, co9 co9Var, View view) {
        this.d = fe2Var;
        this.c = co9Var;
        this.b = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.setAlpha(1.0f);
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        co9 co9Var = this.c;
        fe2 fe2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (fe2Var.y.remove(co9Var)) {
                    fe2Var.u(co9Var);
                    fe2Var.G();
                    return;
                }
                return;
            default:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                if (fe2Var.A.remove(co9Var)) {
                    fe2Var.d(co9Var);
                    fe2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public ae2(fe2 fe2Var, View view, co9 co9Var) {
        this.d = fe2Var;
        this.b = view;
        this.c = co9Var;
    }

    private final void a(Animator animator) {
    }
}
