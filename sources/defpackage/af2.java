package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class af2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final vo9 c;
    public final ff2 d;

    public af2(ff2 ff2Var, vo9 vo9Var, View view) {
        this.d = ff2Var;
        this.c = vo9Var;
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
        vo9 vo9Var = this.c;
        ff2 ff2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (ff2Var.y.remove(vo9Var)) {
                    ff2Var.u(vo9Var);
                    ff2Var.G();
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
                if (ff2Var.A.remove(vo9Var)) {
                    ff2Var.d(vo9Var);
                    ff2Var.G();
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

    public af2(ff2 ff2Var, View view, vo9 vo9Var) {
        this.d = ff2Var;
        this.b = view;
        this.c = vo9Var;
    }

    private final void a(Animator animator) {
    }
}
