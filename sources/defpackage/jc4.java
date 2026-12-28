package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jc4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public jc4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        lc4 lc4Var = (lc4) this.d;
        if (lc4Var.h) {
            lc4Var.d(this.b + this.c, 1.0f);
            if (lc4Var.h) {
                lc4Var.h = false;
            }
            lc4Var.b.a0(lc4Var.f, lc4Var.a);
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
                ugf ugfVar = (ugf) this.d;
                ugfVar.S = false;
                ugfVar.Q = true;
                ugfVar.d0 = this.b;
                ugfVar.e0 = this.c;
                ugfVar.requestLayout();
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
