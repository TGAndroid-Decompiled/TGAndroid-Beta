package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class me3 extends AnimatorListenerAdapter {
    public final byte a;
    public final kg9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final fua h;

    public me3(fua fuaVar, kg9 kg9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = fuaVar;
        this.b = kg9Var;
        this.c = i;
        this.d = view;
        this.e = i2;
        this.f = viewPropertyAnimator;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        int i = this.e;
        int i2 = this.c;
        View view = this.d;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i != 0) {
                    view.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i != 0) {
                    view.setTranslationY(0.0f);
                }
                View view2 = this.b.a;
                if (view2 instanceof xi3) {
                    ((xi3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof jn3) {
                    ((jn3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kg9 kg9Var = this.b;
        fua fuaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                qe3 qe3Var = (qe3) fuaVar;
                qe3Var.P(kg9Var);
                qe3Var.v(kg9Var);
                qe3Var.z.remove(kg9Var);
                qe3Var.G();
                qe3Var.z(kg9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                al3 al3Var = (al3) fuaVar;
                al3Var.v(kg9Var);
                al3Var.w.remove(kg9Var);
                al3Var.A();
                View view = kg9Var.a;
                if (view instanceof xi3) {
                    ((xi3) view).setMoving(false);
                } else if (view instanceof jn3) {
                    ((jn3) view).a = false;
                }
                View view2 = this.d;
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
