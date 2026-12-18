package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class lg3 extends AnimatorListenerAdapter {
    public final byte a;
    public final co9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final r3b h;

    public lg3(r3b r3bVar, co9 co9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = r3bVar;
        this.b = co9Var;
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
                if (view2 instanceof yk3) {
                    ((yk3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof lp3) {
                    ((lp3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        co9 co9Var = this.b;
        r3b r3bVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                pg3 pg3Var = (pg3) r3bVar;
                pg3Var.P(co9Var);
                pg3Var.v(co9Var);
                pg3Var.z.remove(co9Var);
                pg3Var.G();
                pg3Var.z(co9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                an3 an3Var = (an3) r3bVar;
                an3Var.v(co9Var);
                an3Var.w.remove(co9Var);
                an3Var.A();
                View view = co9Var.a;
                if (view instanceof yk3) {
                    ((yk3) view).setMoving(false);
                } else if (view instanceof lp3) {
                    ((lp3) view).a = false;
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
