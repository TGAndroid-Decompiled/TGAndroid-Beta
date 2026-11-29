package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u94 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public u94(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        w94 w94Var = (w94) this.d;
        if (w94Var.h) {
            w94Var.d(this.b + this.c, 1.0f);
            if (w94Var.h) {
                w94Var.h = false;
            }
            w94Var.b.X(w94Var.f, w94Var.a);
        }
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                wmc wmcVar = (wmc) this.d;
                wmcVar.P = false;
                wmcVar.N = true;
                wmcVar.a0 = this.b;
                wmcVar.b0 = this.c;
                wmcVar.requestLayout();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void b(Animator animator) {
    }
}
