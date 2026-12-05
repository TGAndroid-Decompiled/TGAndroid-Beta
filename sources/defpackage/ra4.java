package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ra4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public ra4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        ta4 ta4Var = (ta4) this.d;
        if (ta4Var.h) {
            ta4Var.d(this.b + this.c, 1.0f);
            if (ta4Var.h) {
                ta4Var.h = false;
            }
            ta4Var.b.J(ta4Var.f, ta4Var.a);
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
                mrc mrcVar = (mrc) this.d;
                mrcVar.P = false;
                mrcVar.N = true;
                mrcVar.a0 = this.b;
                mrcVar.b0 = this.c;
                mrcVar.requestLayout();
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
