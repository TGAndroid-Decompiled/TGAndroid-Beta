package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class db2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final ub9 c;
    public final jb2 d;

    public db2(jb2 jb2Var, ub9 ub9Var, View view) {
        this.d = jb2Var;
        this.c = ub9Var;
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
        ub9 ub9Var = this.c;
        jb2 jb2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (jb2Var.y.remove(ub9Var)) {
                    jb2Var.u(ub9Var);
                    jb2Var.G();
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
                if (jb2Var.A.remove(ub9Var)) {
                    jb2Var.d(ub9Var);
                    jb2Var.G();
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

    public db2(jb2 jb2Var, View view, ub9 ub9Var) {
        this.d = jb2Var;
        this.b = view;
        this.c = ub9Var;
    }

    private final void a(Animator animator) {
    }
}
