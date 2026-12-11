package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class de3 extends AnimatorListenerAdapter {
    public final byte a;
    public final zf9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final iua h;

    public de3(iua iuaVar, zf9 zf9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = iuaVar;
        this.b = zf9Var;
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
                if (view2 instanceof xh3) {
                    ((xh3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof km3) {
                    ((km3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zf9 zf9Var = this.b;
        iua iuaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                he3 he3Var = (he3) iuaVar;
                he3Var.P(zf9Var);
                he3Var.v(zf9Var);
                he3Var.z.remove(zf9Var);
                he3Var.G();
                he3Var.z(zf9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                zj3 zj3Var = (zj3) iuaVar;
                zj3Var.v(zf9Var);
                zj3Var.w.remove(zf9Var);
                zj3Var.A();
                View view = zf9Var.a;
                if (view instanceof xh3) {
                    ((xh3) view).setMoving(false);
                } else if (view instanceof km3) {
                    ((km3) view).a = false;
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
