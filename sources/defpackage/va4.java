package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class va4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public va4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        xa4 xa4Var = (xa4) this.d;
        if (xa4Var.h) {
            xa4Var.d(this.b + this.c, 1.0f);
            if (xa4Var.h) {
                xa4Var.h = false;
            }
            xa4Var.b.J(xa4Var.f, xa4Var.a);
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
                urc urcVar = (urc) this.d;
                urcVar.P = false;
                urcVar.N = true;
                urcVar.a0 = this.b;
                urcVar.b0 = this.c;
                urcVar.requestLayout();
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
