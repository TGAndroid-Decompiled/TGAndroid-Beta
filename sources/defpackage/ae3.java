package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ae3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ef9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final rta h;

    public ae3(rta rtaVar, ef9 ef9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = rtaVar;
        this.b = ef9Var;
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
                if (view2 instanceof sh3) {
                    ((sh3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof hm3) {
                    ((hm3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ef9 ef9Var = this.b;
        rta rtaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                ee3 ee3Var = (ee3) rtaVar;
                ee3Var.P(ef9Var);
                ee3Var.v(ef9Var);
                ee3Var.z.remove(ef9Var);
                ee3Var.G();
                ee3Var.z(ef9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                wj3 wj3Var = (wj3) rtaVar;
                wj3Var.v(ef9Var);
                wj3Var.w.remove(ef9Var);
                wj3Var.A();
                View view = ef9Var.a;
                if (view instanceof sh3) {
                    ((sh3) view).setMoving(false);
                } else if (view instanceof hm3) {
                    ((hm3) view).a = false;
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
