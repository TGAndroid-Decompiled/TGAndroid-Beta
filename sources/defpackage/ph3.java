package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ph3 extends AnimatorListenerAdapter {
    public final byte a;
    public final vp9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final n5b h;

    public ph3(n5b n5bVar, vp9 vp9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = n5bVar;
        this.b = vp9Var;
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
                if (view2 instanceof cm3) {
                    ((cm3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof qq3) {
                    ((qq3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vp9 vp9Var = this.b;
        n5b n5bVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                th3 th3Var = (th3) n5bVar;
                th3Var.P(vp9Var);
                th3Var.v(vp9Var);
                th3Var.z.remove(vp9Var);
                th3Var.G();
                th3Var.z(vp9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                fo3 fo3Var = (fo3) n5bVar;
                fo3Var.v(vp9Var);
                fo3Var.w.remove(vp9Var);
                fo3Var.A();
                View view = vp9Var.a;
                if (view instanceof cm3) {
                    ((cm3) view).setMoving(false);
                } else if (view instanceof qq3) {
                    ((qq3) view).a = false;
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
