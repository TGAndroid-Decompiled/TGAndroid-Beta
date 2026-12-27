package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class hh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final pp9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final g5b h;

    public hh3(g5b g5bVar, pp9 pp9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = g5bVar;
        this.b = pp9Var;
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
                if (view2 instanceof vl3) {
                    ((vl3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof jq3) {
                    ((jq3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pp9 pp9Var = this.b;
        g5b g5bVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                lh3 lh3Var = (lh3) g5bVar;
                lh3Var.P(pp9Var);
                lh3Var.v(pp9Var);
                lh3Var.z.remove(pp9Var);
                lh3Var.G();
                lh3Var.z(pp9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                yn3 yn3Var = (yn3) g5bVar;
                yn3Var.v(pp9Var);
                yn3Var.w.remove(pp9Var);
                yn3Var.A();
                View view = pp9Var.a;
                if (view instanceof vl3) {
                    ((vl3) view).setMoving(false);
                } else if (view instanceof jq3) {
                    ((jq3) view).a = false;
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
