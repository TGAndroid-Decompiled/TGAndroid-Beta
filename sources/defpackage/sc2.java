package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class sc2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final zf9 c;
    public final xc2 d;

    public sc2(xc2 xc2Var, zf9 zf9Var, View view) {
        this.d = xc2Var;
        this.c = zf9Var;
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
        zf9 zf9Var = this.c;
        xc2 xc2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (xc2Var.y.remove(zf9Var)) {
                    xc2Var.u(zf9Var);
                    xc2Var.G();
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
                if (xc2Var.A.remove(zf9Var)) {
                    xc2Var.d(zf9Var);
                    xc2Var.G();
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

    public sc2(xc2 xc2Var, View view, zf9 zf9Var) {
        this.d = xc2Var;
        this.b = view;
        this.c = zf9Var;
    }

    private final void a(Animator animator) {
    }
}
