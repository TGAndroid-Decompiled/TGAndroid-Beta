package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class bd3 extends AnimatorListenerAdapter {
    public final byte a;
    public final vc9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final yqa h;

    public bd3(yqa yqaVar, vc9 vc9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = yqaVar;
        this.b = vc9Var;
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
                if (view2 instanceof tg3) {
                    ((tg3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof il3) {
                    ((il3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vc9 vc9Var = this.b;
        yqa yqaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                fd3 fd3Var = (fd3) yqaVar;
                fd3Var.P(vc9Var);
                fd3Var.v(vc9Var);
                fd3Var.z.remove(vc9Var);
                fd3Var.G();
                fd3Var.z(vc9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                xi3 xi3Var = (xi3) yqaVar;
                xi3Var.v(vc9Var);
                xi3Var.w.remove(vc9Var);
                xi3Var.A();
                View view = vc9Var.a;
                if (view instanceof tg3) {
                    ((tg3) view).setMoving(false);
                } else if (view instanceof il3) {
                    ((il3) view).a = false;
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
