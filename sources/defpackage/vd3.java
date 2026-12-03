package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class vd3 extends AnimatorListenerAdapter {
    public final byte a;
    public final pd9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final sra h;

    public vd3(sra sraVar, pd9 pd9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = sraVar;
        this.b = pd9Var;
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
                if (view2 instanceof nh3) {
                    ((nh3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof cm3) {
                    ((cm3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pd9 pd9Var = this.b;
        sra sraVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                zd3 zd3Var = (zd3) sraVar;
                zd3Var.P(pd9Var);
                zd3Var.v(pd9Var);
                zd3Var.z.remove(pd9Var);
                zd3Var.G();
                zd3Var.z(pd9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                rj3 rj3Var = (rj3) sraVar;
                rj3Var.v(pd9Var);
                rj3Var.w.remove(pd9Var);
                rj3Var.A();
                View view = pd9Var.a;
                if (view instanceof nh3) {
                    ((nh3) view).setMoving(false);
                } else if (view instanceof cm3) {
                    ((cm3) view).a = false;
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
