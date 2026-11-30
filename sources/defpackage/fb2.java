package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class fb2 extends AnimatorListenerAdapter {
    public final byte a;
    public final gc3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final ib2 e;

    public fb2(ib2 ib2Var, gc3 gc3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = ib2Var;
        this.b = gc3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        ib2 ib2Var = this.e;
        gc3 gc3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof ec2) {
                    ((ec2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (ib2Var.B.remove(gc3Var.a)) {
                    ib2Var.d(gc3Var.a);
                    ib2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof ec2) {
                    ((ec2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (ib2Var.B.remove(gc3Var.b)) {
                    ib2Var.d(gc3Var.b);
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
                na9 na9Var = this.b.a;
                return;
            default:
                na9 na9Var2 = this.b.b;
                return;
        }
    }
}
