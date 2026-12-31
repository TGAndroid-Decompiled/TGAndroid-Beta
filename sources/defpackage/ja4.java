package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ja4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public ja4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        la4 la4Var = (la4) this.d;
        if (la4Var.h) {
            la4Var.d(this.b + this.c, 1.0f);
            if (la4Var.h) {
                la4Var.h = false;
            }
            la4Var.b.G0(la4Var.f, la4Var.a);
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
                wsf wsfVar = (wsf) this.d;
                wsfVar.S = false;
                wsfVar.Q = true;
                wsfVar.d0 = this.b;
                wsfVar.e0 = this.c;
                wsfVar.requestLayout();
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
