package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class cb2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final na9 c;
    public final ib2 d;

    public cb2(ib2 ib2Var, na9 na9Var, View view) {
        this.d = ib2Var;
        this.c = na9Var;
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
        na9 na9Var = this.c;
        ib2 ib2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (ib2Var.y.remove(na9Var)) {
                    ib2Var.u(na9Var);
                    ib2Var.G();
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
                if (ib2Var.A.remove(na9Var)) {
                    ib2Var.d(na9Var);
                    ib2Var.G();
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

    public cb2(ib2 ib2Var, View view, na9 na9Var) {
        this.d = ib2Var;
        this.b = view;
        this.c = na9Var;
    }

    private final void a(Animator animator) {
    }
}
