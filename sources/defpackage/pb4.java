package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pb4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public pb4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        rb4 rb4Var = (rb4) this.d;
        if (rb4Var.h) {
            rb4Var.d(this.b + this.c, 1.0f);
            if (rb4Var.h) {
                rb4Var.h = false;
            }
            rb4Var.b.E(rb4Var.f, rb4Var.a);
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
                iuc iucVar = (iuc) this.d;
                iucVar.P = false;
                iucVar.N = true;
                iucVar.a0 = this.b;
                iucVar.b0 = this.c;
                iucVar.requestLayout();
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
