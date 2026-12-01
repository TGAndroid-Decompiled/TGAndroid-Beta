package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class bd3 extends AnimatorListenerAdapter {
    public final byte a;
    public final zc9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final cra h;

    public bd3(cra craVar, zc9 zc9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = craVar;
        this.b = zc9Var;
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
        zc9 zc9Var = this.b;
        cra craVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                fd3 fd3Var = (fd3) craVar;
                fd3Var.P(zc9Var);
                fd3Var.v(zc9Var);
                fd3Var.z.remove(zc9Var);
                fd3Var.G();
                fd3Var.z(zc9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                xi3 xi3Var = (xi3) craVar;
                xi3Var.v(zc9Var);
                xi3Var.w.remove(zc9Var);
                xi3Var.A();
                View view = zc9Var.a;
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
