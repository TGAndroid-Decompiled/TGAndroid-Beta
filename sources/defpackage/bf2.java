package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class bf2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final vp9 c;
    public final gf2 d;

    public bf2(gf2 gf2Var, vp9 vp9Var, View view) {
        this.d = gf2Var;
        this.c = vp9Var;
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
        vp9 vp9Var = this.c;
        gf2 gf2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (gf2Var.y.remove(vp9Var)) {
                    gf2Var.u(vp9Var);
                    gf2Var.G();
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
                if (gf2Var.A.remove(vp9Var)) {
                    gf2Var.d(vp9Var);
                    gf2Var.G();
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

    public bf2(gf2 gf2Var, View view, vp9 vp9Var) {
        this.d = gf2Var;
        this.b = view;
        this.c = vp9Var;
    }

    private final void a(Animator animator) {
    }
}
