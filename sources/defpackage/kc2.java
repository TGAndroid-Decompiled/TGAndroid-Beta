package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class kc2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final od9 c;
    public final pc2 d;

    public kc2(pc2 pc2Var, od9 od9Var, View view) {
        this.d = pc2Var;
        this.c = od9Var;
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
        od9 od9Var = this.c;
        pc2 pc2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (pc2Var.y.remove(od9Var)) {
                    pc2Var.u(od9Var);
                    pc2Var.G();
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
                if (pc2Var.A.remove(od9Var)) {
                    pc2Var.d(od9Var);
                    pc2Var.G();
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

    public kc2(pc2 pc2Var, View view, od9 od9Var) {
        this.d = pc2Var;
        this.b = view;
        this.c = od9Var;
    }

    private final void a(Animator animator) {
    }
}
