package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class fe3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ig9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final oua h;

    public fe3(oua ouaVar, ig9 ig9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = ouaVar;
        this.b = ig9Var;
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
                if (view2 instanceof yh3) {
                    ((yh3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof lm3) {
                    ((lm3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ig9 ig9Var = this.b;
        oua ouaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                je3 je3Var = (je3) ouaVar;
                je3Var.P(ig9Var);
                je3Var.v(ig9Var);
                je3Var.z.remove(ig9Var);
                je3Var.G();
                je3Var.z(ig9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                ak3 ak3Var = (ak3) ouaVar;
                ak3Var.v(ig9Var);
                ak3Var.w.remove(ig9Var);
                ak3Var.A();
                View view = ig9Var.a;
                if (view instanceof yh3) {
                    ((yh3) view).setMoving(false);
                } else if (view instanceof lm3) {
                    ((lm3) view).a = false;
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
