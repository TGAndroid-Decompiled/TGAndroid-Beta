package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ve2 extends AnimatorListenerAdapter {
    public final byte a;
    public final jh3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final ye2 e;

    public ve2(ye2 ye2Var, jh3 jh3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = ye2Var;
        this.b = jh3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        ye2 ye2Var = this.e;
        jh3 jh3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof wf2) {
                    ((wf2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (ye2Var.B.remove(jh3Var.a)) {
                    ye2Var.d(jh3Var.a);
                    ye2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof wf2) {
                    ((wf2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (ye2Var.B.remove(jh3Var.b)) {
                    ye2Var.d(jh3Var.b);
                    ye2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                pp9 pp9Var = this.b.a;
                return;
            default:
                pp9 pp9Var2 = this.b.b;
                return;
        }
    }
}
