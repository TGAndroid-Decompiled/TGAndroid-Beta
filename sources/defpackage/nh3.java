package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class nh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final vo9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final o4b h;

    public nh3(o4b o4bVar, vo9 vo9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = o4bVar;
        this.b = vo9Var;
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
                if (view2 instanceof am3) {
                    ((am3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof oq3) {
                    ((oq3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vo9 vo9Var = this.b;
        o4b o4bVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                rh3 rh3Var = (rh3) o4bVar;
                rh3Var.P(vo9Var);
                rh3Var.v(vo9Var);
                rh3Var.z.remove(vo9Var);
                rh3Var.G();
                rh3Var.z(vo9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                do3 do3Var = (do3) o4bVar;
                do3Var.v(vo9Var);
                do3Var.w.remove(vo9Var);
                do3Var.A();
                View view = vo9Var.a;
                if (view instanceof am3) {
                    ((am3) view).setMoving(false);
                } else if (view instanceof oq3) {
                    ((oq3) view).a = false;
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
