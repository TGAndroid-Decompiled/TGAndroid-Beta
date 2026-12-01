package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class bd3 extends AnimatorListenerAdapter {
    public final byte a;
    public final yc9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final bra h;

    public bd3(bra braVar, yc9 yc9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = braVar;
        this.b = yc9Var;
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
        yc9 yc9Var = this.b;
        bra braVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                fd3 fd3Var = (fd3) braVar;
                fd3Var.P(yc9Var);
                fd3Var.v(yc9Var);
                fd3Var.z.remove(yc9Var);
                fd3Var.G();
                fd3Var.z(yc9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                xi3 xi3Var = (xi3) braVar;
                xi3Var.v(yc9Var);
                xi3Var.w.remove(yc9Var);
                xi3Var.A();
                View view = yc9Var.a;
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
