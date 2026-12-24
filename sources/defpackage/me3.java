package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class me3 extends AnimatorListenerAdapter {
    public final byte a;
    public final cj9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final vxa h;

    public me3(vxa vxaVar, cj9 cj9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = vxaVar;
        this.b = cj9Var;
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
                if (view2 instanceof ii3) {
                    ((ii3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof xm3) {
                    ((xm3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cj9 cj9Var = this.b;
        vxa vxaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                qe3 qe3Var = (qe3) vxaVar;
                qe3Var.P(cj9Var);
                qe3Var.v(cj9Var);
                qe3Var.z.remove(cj9Var);
                qe3Var.G();
                qe3Var.z(cj9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                mk3 mk3Var = (mk3) vxaVar;
                mk3Var.v(cj9Var);
                mk3Var.w.remove(cj9Var);
                mk3Var.A();
                View view = cj9Var.a;
                if (view instanceof ii3) {
                    ((ii3) view).setMoving(false);
                } else if (view instanceof xm3) {
                    ((xm3) view).a = false;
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
