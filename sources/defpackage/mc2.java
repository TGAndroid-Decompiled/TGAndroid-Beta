package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class mc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final wd3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final pc2 e;

    public mc2(pc2 pc2Var, wd3 wd3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = pc2Var;
        this.b = wd3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        pc2 pc2Var = this.e;
        wd3 wd3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof ld2) {
                    ((ld2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (pc2Var.B.remove(wd3Var.a)) {
                    pc2Var.d(wd3Var.a);
                    pc2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof ld2) {
                    ((ld2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (pc2Var.B.remove(wd3Var.b)) {
                    pc2Var.d(wd3Var.b);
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
                ue9 ue9Var = this.b.a;
                return;
            default:
                ue9 ue9Var2 = this.b.b;
                return;
        }
    }
}
